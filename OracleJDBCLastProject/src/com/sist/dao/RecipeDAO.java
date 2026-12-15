package com.sist.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.sist.commons.DBUtil;
import com.sist.vo.RecipeVO;

public class RecipeDAO {
	
	private Connection conn;
	private PreparedStatement ps;
	private DBUtil db = new DBUtil();
	private static RecipeDAO dao;
	private final int ROWSIZE = 12;
	
	public static RecipeDAO getInstance() {
		
		if(dao == null) {
			dao = new RecipeDAO();
		}
		return dao;
	}
	
	public List<RecipeVO> RecipeListData(int page) {
		
		List<RecipeVO> list = new ArrayList<RecipeVO>();
		
		try {
			conn = db.getConnection();
			String sql = "SELECT no, name, type, poster "
					+ "FROM food "
					+ "ORDER BY no ASC "
					+ "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
			ps = conn.prepareStatement(sql);
			int start = (page * ROWSIZE) - ROWSIZE;
			ps.setInt(1, start);
			ps.setInt(2, ROWSIZE);
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				
				RecipeVO vo = new RecipeVO();
				vo.setNo(rs.getInt(1));
				vo.setName(rs.getString(2));
				vo.setType(rs.getString(3));
				vo.setPoster(rs.getString(4));
				
				list.add(vo);
			}
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
			db.disConnection(conn, ps);
		}
		return list;
		
		
	}
	
	public int RecipeTotalPage() {
		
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
}
