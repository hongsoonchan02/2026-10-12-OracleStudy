package com.sist.dao;
import java.util.*;
import java.sql.*;
import com.sist.vo.*;
import com.sist.commons.*;
public class QnABoardDAO {
  private Connection conn;
  private PreparedStatement ps;
  private DBUtil db=new DBUtil();
  private static QnABoardDAO dao;
  
  public static QnABoardDAO getInstance()
  {
	  if(dao==null)
		  dao=new QnABoardDAO();
	  return dao;
  }
  // 목록 읽기 
  public List<QnABoardVO> qnaListData(int page)
  {
	  List<QnABoardVO> list=new ArrayList<QnABoardVO>();
	  try
	  {
		  conn=db.getConnection();
		  String sql="SELECT no,subject,name,regdate,hit,group_tab "
				    +"FROM qna_board "
				    +"ORDER BY group_id DESC,group_step ASC "
				    +"OFFSET ? ROWS FETCH NEXT 10 ROWS ONLY";
		  ps=conn.prepareStatement(sql);
		  int start=(page*10)-10;
		  ps.setInt(1, start);
		  ResultSet rs=ps.executeQuery();
		  while(rs.next())
		  {
			  QnABoardVO vo=new QnABoardVO();
			  vo.setNo(rs.getInt(1));
			  vo.setSubject(rs.getString(2));
			  vo.setName(rs.getString(3));
			  vo.setRegdate(rs.getDate(4));
			  vo.setHit(rs.getInt(5));
			  vo.setGroup_tab(rs.getInt(6));
			  
			  list.add(vo);
		  }
		  rs.close();
	  }catch(Exception ex)
	  {
		  ex.printStackTrace();
	  }
	  finally
	  {
		  db.disConnection(conn, ps);
	  }
	  return list;
  }
  // 총페이지 => detail.jsp?no=<%=no%>
  /*
   *   SELECT =>검색 
   *   SELECT * | column_list
   *   FROM table_name|view_name|SELECT ~~
   *   [
   *      WHERE 
   *      GROUP BY 
   *      HAVING 
   *      ORDER BY
   *   ]
   *   
   *   내장 함수 
   *   --------
   *   숫자 : CEIL / MOD / ROUND 
   */
  public int qnaTotalPage()
  {
	  int total=0;
	  try
	  {
		  conn=db.getConnection();
		  String sql="SELECT CEIL(COUNT(*)/10) FROM qna_board";
		  ps=conn.prepareStatement(sql);
		  ResultSet rs=ps.executeQuery();
		  rs.next();
		  total=rs.getInt(1);
		  rs.close();
	  }catch(Exception ex)
	  {
		  ex.printStackTrace();
	  }
	  finally
	  {
		  db.disConnection(conn, ps);
	  }
	  return total;
  }
  // 추가 INSERT => COMMIT  qna_boardVO=ROW
  public void qnaInsert(QnABoardVO vo)
  {
	  try
	  {
		  conn=db.getConnection();
		  String sql="INSERT INTO qna_board(no,name,subject,content,pwd,group_id) "
				    +"VALUES(qna_no_seq.nextval,?,?,?,?,"
				    +"(SELECT NVL(MAX(group_id)+1,1) FROM qna_board))";
		  ps=conn.prepareStatement(sql);
		  // ? 값을 채운다 
		  ps.setString(1, vo.getName());
		  ps.setString(2, vo.getSubject());
		  ps.setString(3, vo.getContent());
		  ps.setString(4, vo.getPwd());
		  
		  ps.executeUpdate();
	  }catch(Exception ex)
	  {
		  ex.printStackTrace();
	  }
	  finally
	  {
		  db.disConnection(conn, ps);
	  }
  }
  // 상세보기 
  public QnABoardVO qnaDetailData(int no)
  {
	  QnABoardVO vo=new QnABoardVO();
	  try
	  {
		  conn=db.getConnection();
		  String sql="UPDATE qna_board SET "
				    +"hit=hit+1 "
				    +"WHERE no=?";
		  ps=conn.prepareStatement(sql);
		  ps.setInt(1, no);
		  ps.executeUpdate();
		  
		  
		  sql="SELECT no,name,subject,content,hit,regdate "
		     +"FROM qna_board "
			 +"WHERE no=?";
		  ps=conn.prepareStatement(sql);
		  ps.setInt(1, no);
		  ResultSet rs=ps.executeQuery();
		  rs.next();
		  vo.setNo(rs.getInt(1));
		  vo.setName(rs.getString(2));
		  vo.setSubject(rs.getString(3));
		  vo.setContent(rs.getString(4));
		  vo.setHit(rs.getInt(5));
		  vo.setRegdate(rs.getDate(6));
		  rs.close();
	  }catch(Exception ex)
	  {
		  ex.printStackTrace();
	  }
	  finally
	  {
		  db.disConnection(conn, ps);
	  }
	  return vo;
  }
  // 답변 
  /*                      gi  gs  gt  root  depth 
   *    AAAAAA            1    0   0
   *       => KKKKKK       1    1   1
   *      => KKKKK        1    2   1
   *      => DDDDD        1    3   1
   *      => BBBBBB       1    4   1  gs+1 gt+1
   *      
   *        => CCCCCC     1    5   2  
   */
  // 대댓글 
  public void qnaReplyInsert(int pno,QnABoardVO vo)
  {
	  try
	  {
		  // 1. 연결 
		  conn=db.getConnection();
		  conn.setAutoCommit(false); // 트랜잭션 
		  // 2. SQL 문장 여러개 
		  String sql="SELECT group_id,group_step,group_tab "
				    +"FROM qna_board "
				    +"WHERE no=?";
		  ps=conn.prepareStatement(sql);
		  ps.setInt(1, pno);
		  ResultSet rs=ps.executeQuery();
		  rs.next();
		  int gi=rs.getInt(1);
		  int gs=rs.getInt(2);
		  int gt=rs.getInt(3);
		  rs.close();
		  
		  // 변경 => UPDATE 
		  sql="UPDATE qna_board SET "
		     +"group_step=group_step+1 "
			 +"WHERE group_id=? AND group_step>?";
		  ps=conn.prepareStatement(sql);
		  ps.setInt(1, gi);
		  ps.setInt(2, gs);
		  ps.executeUpdate();
		  // 실제 => INSERT 
		  // 값을 채운다 
		  sql="INSERT INTO qna_board(no,name,subject,content,pwd,"
			  +"group_id,group_step,group_tab,root) "
			  +"VALUES(qna_no_seq.nextval,?,?,?,?,?,?,?,?)";
		  ps=conn.prepareStatement(sql);
		  ps.setString(1, vo.getName());
		  ps.setString(2, vo.getSubject());
		  ps.setString(3, vo.getContent());
		  ps.setString(4, vo.getPwd());
		  ps.setInt(5, gi);
		  ps.setInt(6, gs+1);
		  ps.setInt(7, gt+1);
		  ps.setInt(8, pno);
		  ps.executeUpdate();
		  // depth => UPDATE
		  
		  sql="UPDATE qna_board SET "
		     +"depth=depth+1 "
			 +"WHERE no=?";
		  ps=conn.prepareStatement(sql);
		  ps.setInt(1, pno);
		  ps.executeUpdate();
		  conn.commit(); // 모든 명령어 수행 => 오라클에 저장 
	  }catch(Exception ex)
	  {
		  ex.printStackTrace();
		  try
		  {
			  conn.rollback(); // 모든 명령어 취소 
		  }catch(Exception e) {}
	  }
	  finally
	  {
		  try
		  {
			  conn.setAutoCommit(true);// 원상복귀
		  }catch(Exception ex) {}
		  db.disConnection(conn, ps);
	  }
  }
  // 수정 
  // 삭제  ==> CRUD ==> 스프링에서 => @Transactional 
  // 모든 SQL문장을 한개로 취급 => 기능하개당 => SQL여러개일 수 있다 
  public boolean qnaDelete(int no,String pwd)
  {
	  boolean bCheck=false;
	  try
	  {
		  conn=db.getConnection();
		  conn.setAutoCommit(false);
		  // 1. 비밀번호 확인 
		  String sql="SELECT pwd,root,depth "
				    +"FROM qna_board "
				    +"WHERE no=?";
		  ps=conn.prepareStatement(sql);
		  ps.setInt(1, no);
		  ResultSet rs=ps.executeQuery();
		  rs.next();
		  String db_pwd=rs.getString(1);
		  int root=rs.getInt(2);
		  int depth=rs.getInt(3);
		  rs.close();
		  
		  if(db_pwd.equals(pwd))
		  {
			  bCheck=true;
			  
			  if(depth==0)
			  {
				  sql="DELETE FROM qna_board "
					 +"WHERE no=?";
				  ps=conn.prepareStatement(sql);
				  ps.setInt(1, no);
				  ps.executeUpdate();
			  }
			  else
			  {
				  String msg="관리자가 삭제한 게시물입니다";
				  sql="UPDATE qna_board SET "
					 +"subject=?,content=? "
					 +"WHERE no=?";
				  ps=conn.prepareStatement(sql);
				  ps.setString(1, msg);
				  ps.setString(2, msg);
				  ps.setInt(3, no);
				  ps.executeUpdate();
			  }
			  
			  sql="UPDATE qna_board SET "
				 +"depth=depth-1 "
				 +"WHERE no=?";
			  ps=conn.prepareStatement(sql);
			  ps.setInt(1, root);
			  ps.executeUpdate();
		  }
		  // 2. root , depth 읽기 
		  // 3. depth==0 / depth!=0 
		  //    DELETE     UPDATE 
		  // 4. depth감소 =>  일괄 처리 => 금융권  
		  conn.commit();
	  }catch(Exception ex)
	  {
		  ex.printStackTrace();
		  try
		  {
			  conn.rollback();
		  }catch(Exception e) {}
	  }
	  finally
	  {
		  try
		  {
			  conn.setAutoCommit(true);
		  }catch(Exception e) {}
		  
		  db.disConnection(conn, ps);
	  }
	  return bCheck;
  }
}