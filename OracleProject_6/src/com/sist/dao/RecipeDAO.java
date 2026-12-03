package com.sist.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.sist.commons.DBUtil;
import com.sist.vo.RecipeVO;

public class RecipeDAO {

	private DBUtil db = new DBUtil();
	private Connection conn;
	private PreparedStatement ps;
	
	public List<RecipeVO> recipeFindData(String type, String fd) {
		
		List<RecipeVO> list = new ArrayList<RecipeVO>();
		
		try {
			conn = db.getConnection();
			String sql = "SELECT no, title, chef, poster, rownum "
					+ "FROM (SELECT no, title, chef, poster FROM recipe ORDER BY no ASC "
					+ "WHERE " + type + " LIKE '%'||?||'%' "
					+ "AND rownum <= 5";
			ps = conn.prepareStatement(sql);
			ps.setString(1, fd);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				
				RecipeVO vo = new RecipeVO();
				vo.setNo(rs.getInt(1));
				vo.setTitle(rs.getString(2));
				vo.setChef(rs.getString(3));
				vo.setPoster(rs.getString(4));
				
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
}
