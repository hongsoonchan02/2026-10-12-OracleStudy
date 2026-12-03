package com.sist.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.sist.vo.*;

public class RecipeDAO {

    private static final String URL = "jdbc:oracle:thin:@localhost:1521:XE";
    private static final String USER = "hr";
    private static final String PASSWORD = "happy";

    private static RecipeDAO dao;

    // 1. 드라이버 등록
    private RecipeDAO() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // 2. 싱글턴 인스턴스 반환
    public static synchronized RecipeDAO getInstance() {
        if (dao == null) {
            dao = new RecipeDAO();
        }
        return dao;
    }

    // 3. 연결 생성 (호출마다 새 Connection 반환)
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // 4. 레시피 저장 (스레드 안전하도록 지역 변수 + try-with-resources 사용)
    public void recipeInsert(RecipeVO vo) {
        String sql = "INSERT INTO recipe VALUES(recipe_no_seq.nextval, ?, ?, ?, ?, 0)";

        try (
            Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setString(1, vo.getTitle());
            ps.setString(2, vo.getPoster());
            ps.setString(3, vo.getChef());
            ps.setString(4, vo.getLink());

            ps.executeUpdate();
        } catch (Exception ex) {
            System.out.println("DB 저장 실패(" + vo.getTitle() + "): " + ex.getMessage());
        }
    }
    /*
     *   no       NUMBER PRIMARY KEY,
	    name     VARCHAR2(100) NOT NULL,
	    type     VARCHAR2(200) NOT NULL,
	    phone    VARCHAR2(20) NOT NULL,
	    address  VARCHAR2(500) NOT NULL,
	    price    VARCHAR2(30),
	    score    NUMBER(2,1),
	    theme    CLOB NOT NULL,
	    time     VARCHAR2(50),
	    reserve  VARCHAR2(100),
	    parking  VARCHAR2(100) NOT NULL,
	    content  CLOB NOT NULL,
	    poster   VARCHAR2(260) NOT NULL,
	    images   CLOB,
	    hit      NUMBER DEFAULT 0
     */
    public void foodInsert(FoodVO vo) {
        String sql = "INSERT INTO food VALUES(food_no_seq.nextval, ?, ?, ?, ?, ?,? ,? ,? ,? ,?,?,?,0 )";

        try (
            Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setString(1, vo.getName());
            ps.setString(2, vo.getType());
            ps.setString(3, vo.getPhone());
            ps.setString(4, vo.getAddress());
            ps.setString(5, vo.getPrice());
            ps.setDouble(6, vo.getScore());
            ps.setString(7, vo.getTheme());
            ps.setString(8, vo.getTime());
            ps.setString(9, vo.getReserve());
            ps.setString(10, vo.getParking());
            ps.setString(11, vo.getContent());
            ps.setString(12, vo.getPoster());

            ps.executeUpdate();
        } catch (Exception ex) {
//            System.out.println("DB 저장 실패(" + vo.getName() + "): " + ex.getMessage());
        	ex.printStackTrace();
        }
    }
}