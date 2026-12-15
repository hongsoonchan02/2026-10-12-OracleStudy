package com.sist.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.sist.commons.DBUtil;
import com.sist.vo.FoodVO;

public class FoodDAO {
	
	private Connection conn;
	private PreparedStatement ps;
	private DBUtil db = new DBUtil();
	private final int ROWSIZE = 12;
	private static FoodDAO dao;
	
	public static FoodDAO getInstance() {
		
		if(dao == null) {
			dao = new FoodDAO();
		}
		return dao;
	}
	
	// 기능
	// 1. 목록 ==> 페이징 기법
	public List<FoodVO> foodListData(int page) {
		
		List<FoodVO> list = new ArrayList<FoodVO>();
		// 1차 정리 Collection 클래스 정리 : ArrayList / HashSet / HashMap
		// 예외처리 => try~catch~finally / throws
		try {
			// 1. 연결
			conn = db.getConnection();
			// 2. SQL 문장 생성
			String sql = "SELECT no, name, type, poster "
					+ "FROM food "
					+ "ORDER BY no ASC "
					+ "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
					// MySQL : LIMIT ?, 12
					// 갯수 => OFFSET => 0번부터
			// 3. 미리 오라클 전송
			ps = conn.prepareStatement(sql);
			// 4. 실행전에 ?가 있는 경우에는 값을 채운다
			int start = (page * ROWSIZE) - ROWSIZE;
			ps.setInt(1,  start);
			ps.setInt(2, ROWSIZE);
			// 5. 실행 결과 => ResultSet
			ResultSet rs = ps.executeQuery();
			// 6. rs의 위치 첫번째 줄로 이동 => next()
			while(rs.next()) {
				
				FoodVO vo = new FoodVO();
				vo.setNo(rs.getInt(1));
				vo.setName(rs.getString(2));
				vo.setType(rs.getString(3));
				vo.setPoster(rs.getString(4));
				
				list.add(vo);
			}
			rs.close();
			
		} catch(Exception e) {
			e.printStackTrace(); // 오류 확인
		} finally {
			// try : 정상 수행, catch : 오류, finally : 상관없이 무조건 수행
			db.disConnection(conn, ps);
		}
		return list;
	}
	
	// 1-1 총페이지
	public int foodTotalPage() {
		
		int total = 0;
		
		try {
			conn = db.getConnection();
			String sql = "SELECT CEIL(COUNT(*) / " + ROWSIZE + ") FROM food";
			ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			rs.next();
			total = rs.getInt(1);
			rs.close();
		} catch(Exception e) {
			
		} finally {
			db.disConnection(conn, ps);
		}
		
		return total;
	}
	
	// 1-2 인기순위 Top 10 => rownum 확인
	public List<FoodVO> foodTop10() {
		
		List<FoodVO> list = new ArrayList<FoodVO>();
		
		try {
			conn = db.getConnection();
			String sql = "SELECT no, poster, name, hit "
					+ "FROM (SELECT no, poster, name, hit "
					+ "FROM food ORDER BY hit DESC) "
					+ "WHERE rownum <= 10";
			ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				FoodVO vo = new FoodVO();
				vo.setNo(rs.getInt(1));
				vo.setPoster(rs.getString(2));
				vo.setName(rs.getString(3));
				vo.setHit(rs.getInt(4));
				list.add(vo);
			}
			rs.close();
		} catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	// 2. 상세보기 ==> WHERE
	public FoodVO foodDetailData(int no) {
		
		FoodVO vo = new FoodVO();
		// 1. 조회수 증가
		try {
			conn = db.getConnection();
			String sql = "UPDATE food SET "
					+ "hit = hit + 1 "
					+ "WHERE no = ?";
			ps = conn.prepareStatement(sql);
			ps.setInt(1,  no);
			ps.executeUpdate();
			
			sql = "SELECT no, name, poster, type, phone, address, "
					+ "score, theme, time, price, content, parking "
					+ "FROM food "
					+ "WHERE no = ?";
			ps = conn.prepareStatement(sql);
			ps.setInt(1,  no);
			ResultSet rs = ps.executeQuery();
			rs.next();
			vo.setNo(rs.getInt(1));
			vo.setName(rs.getString(2));
			vo.setPoster(rs.getString(3));
			vo.setType(rs.getString(4));
			vo.setPhone(rs.getString(5));
			vo.setAddress(rs.getString(6));
			vo.setScore(rs.getDouble(7));
			vo.setTheme(rs.getString(8));
			vo.setTime(rs.getString(9));
			vo.setPrice(rs.getString(10));
			vo.setContent(rs.getString(11));
			vo.setParking(rs.getString(12));
			rs.close();
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
			db.disConnection(conn, ps);
		}
		// 2. 실제 출력 데이터 
		return vo;
	}
	// 3. 검색
	public List<FoodVO> foodFindData(int page, String category, String fd) {
		
		List<FoodVO> list = new ArrayList<FoodVO>();
		
		try {
			conn = db.getConnection();
			String sql = "SELECT no, poster, name, address, type, score "
					+ "FROM food "
					+ "WHERE " + category + " LIKE '%'||?||'%' "
							+ "OFFSET ? ROWS FETCH NEXT 20 ROWS ONLY";
			
			ps = conn.prepareStatement(sql);
			ps.setString(1, fd);
			ps.setInt(2, (page-1)*20);
			
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				
				FoodVO vo = new FoodVO();
				vo.setNo(rs.getInt(1));
				vo.setPoster(rs.getString(2));
				vo.setName(rs.getString(3));
				vo.setAddress(rs.getString(4));
				vo.setType(rs.getString(5));
				vo.setScore(rs.getDouble(6));
				
				list.add(vo);
			}
			rs.close();
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
			db.disConnection(conn, ps);
		}
		return list;
	}
	
	// 3-1 총페이지
	public int foodFindTotalPage(String category, String fd) {
		
		int total = 0;
		
		try {
			conn = db.getConnection();
			String sql = "SELECT CEIL(COUNT(*) / 20) "
					+ "FROM food "
					+ "WHERE " + category + " LIKE '%'||?||'%'";
			ps = conn.prepareStatement(sql);
			ps.setString(1, fd);
			ResultSet rs = ps.executeQuery();
			rs.next();
			total = rs.getInt(1);
			rs.close();
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
			db.disConnection(conn, ps);
		}
		
		return total;
	}
	// 4. 예약 ==> DML 사용 여부 => 회원가입 / 로그인

}
