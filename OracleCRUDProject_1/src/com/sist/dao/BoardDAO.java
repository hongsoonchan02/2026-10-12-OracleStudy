package com.sist.dao;
import java.util.*;
import java.sql.*;
public class BoardDAO {
   private Connection conn;//오라클 연결 => Socket
   private PreparedStatement ps; //송수신 (SQL전송 => 결과값 받는)
   // BufferedReader / OutputStream 
   private final String URL="jdbc:oracle:thin:@localhost:1521:XE";
   // 싱글턴 
   private static BoardDAO dao;
   
   // 1. 드라이버 등록 
   public BoardDAO()
   {
	   try
	   {
		   Class.forName("oracle.jdbc.driver.OracleDriver");
	   }catch(Exception ex)
	   {
		   ex.printStackTrace();
	   }
   }
   // 2. 싱글턴 => 접속자 한명당 1개만 사용이 가능 => 메모리 절약 (메모리 누수)
   public static BoardDAO getIntance()
   {
	   if(dao==null)
		   dao=new BoardDAO();
	   return dao;
   }
   // 3. 연결 
   public void getConnection()
   {
	   try
	   {
		   conn=DriverManager.getConnection(URL,"hr","happy");
	   }catch(Exception ex) {}
   }
   // 4. 닫기
   public void disConnection()
   {
	   try
	   {
		   if(ps!=null) ps.close();
		   if(conn!=null) conn.close();
	   }catch(Exception ex) {}
   }
   /// DAO의 필수 => MyBatis / JPA는 자동으로 추가 
   // 5. 기능 
   // 5-1 목록 출력 ==> 페이지 나누기 => OFFSET => SELECT
   /*
    *   BoardVO 
    *   => 게시물 한개 정보 : 상세보기 , 추가 수정 
    *   List<BoardVO>
    *   => 여러개 게시물 => 목록 / 검색  
    *   
    *      윈도우 / 웹 / 모바일
    *             ---------- JSON 
    *        |    |
    *        ------
    *         | DAO / VO는 변경이 없다 
    *      컬렉션 => 데이터를 모아서 전송 
    */
   public List<BoardVO> boardList(int page)
   {
	   List<BoardVO> list=new ArrayList<BoardVO>();
	   try
	   {
		   // 1. 연결 
		   getConnection();
		   // 2. SQL문장 
		   String sql="SELECT no,subject,name,regdate,hit "
				     +"FROM board "
				     +"ORDER BY no DESC "
				     +"OFFSET ? ROWS FETCH NEXT 10 ROWS ONLY";
		   // OFFSET은 0번 부터 => MySQL LIMIT ?,10
		   // 3. 오라클로 전송 
		   ps=conn.prepareStatement(sql);
		   // 4. ?에 값을 채운다 
		   int start=(page*10)-10;
		   // 1(0) 2(10) 3(20)...
		   ps.setInt(1, start);
		   // 5. SQL문장 실행을 요청 => 결과값 읽기 
		   ResultSet rs=ps.executeQuery();
		   while(rs.next())
		   {
			   // VO에 값을 채운다 => ROW와 매칭 
			   BoardVO vo=new BoardVO();
			   vo.setNo(rs.getInt(1));
			   vo.setSubject(rs.getString(2));
			   vo.setName(rs.getString(3));
			   vo.setRegdate(rs.getDate(4));
			   vo.setHit(rs.getInt(5));
			   /// 한개의 게시물 포함 
			   list.add(vo); 
			   /// 10개의 게시물을 묶는다 
		   }
		   rs.close();
	   }catch(Exception ex)
	   {
		   // 에러 메세지 확인
		   ex.printStackTrace();
	   }
	   finally
	   {
		   // 닫기
		   disConnection();
	   }
	   return list;
   }
   // 5-1-1
   public int boardTotalPage()
   {
	   int total=0;
	   try
	   {
		   // 1. 연결 
		   getConnection();
		   // 2. SQL문장 
		   String sql="SELECT CEIL(COUNT(*)/10) FROM board";
		   // 3. 오라클 전송 
		   ps=conn.prepareStatement(sql);
		   // 4. 실행후에 결과값을 메모리에 저장 
		   ResultSet rs=ps.executeQuery();
		   // 5. 실행된 데이터 첫번째에 커서 이동 
		   rs.next();
		   total=rs.getInt(1);
		   rs.close();
	   }catch(Exception ex)
	   {
		   ex.printStackTrace();
	   }
	   finally
	   {
		   disConnection();
	   }
	   return total;
   }
   // 5-2 추가 ==> INSERT  BoardVO: 게시물 1개
   // 리턴형 / 매개변수 
   public int boardInsert(BoardVO vo)
   {
	   int result = 0;
	   try
	   {
		   getConnection();
		   String sql = "INSERT INTO board(no, name, subject, content, pwd) "
		   		+ "VALUES((SELECT NVL(MAX(no) + 1, 1) FROM board),?,"
		   		+ "?,?,?)";
		   ps = conn.prepareStatement(sql);
		   ps.setString(1,  vo.getName());
		   ps.setString(2, vo.getSubject());
		   ps.setString(3, vo.getContent());
		   ps.setString(4, vo.getPwd());
		   
		   result = ps.executeUpdate();
		   
	   }catch(Exception ex)
	   {
		   ex.printStackTrace();
	   }
	   finally
	   {
		   disConnection();
	   }
	   return result;
   }
   // 5-3 상세보기 ==> WHERE => VO , no
   // 메소드는 한가지 기능 => 재사용, 반복이 많은 경우, 다른 클래스와 연결
   public BoardVO boardDetailData(int no) {
	   
	   BoardVO vo = new BoardVO();
	   try {
		   getConnection();
		   
		   String sql = "UPDATE board SET "
		   		+ "hit = hit + 1 "
		   		+ "WHERE no = ?";
		   
		   ps = conn.prepareStatement(sql);
		   ps.setInt(1, no);
		   ps.executeUpdate(); // 조회수 증가
		   
		   sql = "SELECT no, name, subject, content, regdate, hit "
		   		+ "FROM board "
		   		+ "WHERE no = ?";
		   ps = conn.prepareStatement(sql);
		   ps.setInt(1, no);
		   
		   ResultSet rs = ps.executeQuery();
		   rs.next(); // ROW => 한개인 경우, ROW 여러개 => while
		   // 값을 채운다
		   vo.setNo(rs.getInt(1));
		   vo.setName(rs.getString(2));
		   vo.setSubject(rs.getString(3));
		   vo.setContent(rs.getString(4));
		   vo.setRegdate(rs.getDate(5));
		   vo.setHit(rs.getInt(6));
		   rs.close();
	   } catch(Exception e) {
		   
		   e.printStackTrace();
		   
	   } finally {
		   
		   disConnection();
		   
	   }
	   return vo;
   }
   // 5-4 수정 ==> UPDATE => (VO , no)
   public BoardVO boardUpdateData(int no) {
	   
	   BoardVO vo = new BoardVO();
	   try {
		   getConnection();
		   
		   String sql = "SELECT no, name, subject, content "
		   		+ "FROM board "
		   		+ "WHERE no = ?";
		   ps = conn.prepareStatement(sql);
		   ps.setInt(1, no);
		   
		   ResultSet rs = ps.executeQuery();
		   rs.next(); // ROW => 한개인 경우, ROW 여러개 => while
		   // 값을 채운다
		   vo.setNo(rs.getInt(1));
		   vo.setName(rs.getString(2));
		   vo.setSubject(rs.getString(3));
		   vo.setContent(rs.getString(4));
		   rs.close();
	   } catch(Exception e) {
		   
		   e.printStackTrace();
		   
	   } finally {
		   
		   disConnection();
		   
	   }
	   return vo;
   }
   
   // 게시판 수정
   public boolean boardUpdate(BoardVO vo) {
	   
	   boolean bCheck = false;
	   
	   try {
		   // 1. 연결
		   getConnection();
		   // 2. SQL문장
		   String sql = "SELECT pwd FROM borad "
		   		+ "WHERE no = ?";
		   // 3. 오라클 전송
		   ps = conn.prepareStatement(sql);
		   // 4. ?에 값을 채운다
		   ps.setInt(1,  vo.getNo());
		   // 5. 실행 후 => 결과값 받기
		   ResultSet rs = ps.executeQuery();
		   rs.next(); // 데이터가 있는 곳으로 커서 이동
		   String db_pwd = rs.getString(1);
		   rs.close();
		   
		   if(db_pwd.equals(vo.getPwd())) {
			   
			   // 수정
			   sql = "UPDATE board SET "
			   		+ "name = ?, subject, content = ? "
			   		+ "WHERE no = ?";
			   ps = conn.prepareStatement(sql);
			   ps.setString(1, vo.getName());
			   ps.setString(2,  vo.getSubject());
			   ps.setString(3, vo.getContent());
			   ps.setInt(4, vo.getNo());
			   
			   ps.executeUpdate();
			   
			   bCheck = true;
		   }
	   } catch(Exception e) {
		   e.printStackTrace();
	   } finally {
		   disConnection();
	   }
	   
	   return bCheck;
   }
   // 5-5 삭제 ==> DELETE => no
   public boolean boardDelete(int no, String pwd) {
	   
	   boolean bCheck = false;
	   try {
		   getConnection();
		   String sql = "SELECT pwd FROM board "
		   		+ "WHERE no = ?";
		   ps = conn.prepareStatement(sql);
		   // ?에 값을 채운다.
		   ps.setInt(1,  no);
		   ResultSet rs = ps.executeQuery();
		   rs.next();
		   String db_pwd = rs.getString(1);
		   rs.close();
		   
		   // 비밀번호가 같으면
		   if(db_pwd.equals(pwd)) {
			   
			   sql = "DELETE FROM board "
			   		+ "WHERE no = ?";
			   ps = conn.prepareStatement(sql);
			   ps.setInt(1, no);
			   ps.executeUpdate();
			   bCheck = true; // 화면을 List로 이동
		   }
		   
	   } catch(Exception e) {
		   e.printStackTrace();
	   } finally {
		   disConnection();
	   }
	   return bCheck;
   }
   
}