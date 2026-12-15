package com.sist.dao;
import java.util.*;
import java.sql.*;
import com.sist.vo.*;
import com.sist.commons.*;
public class MemberDAO {
   private Connection conn;
   private PreparedStatement ps;
   private DBUtil db=new DBUtil();
   private static MemberDAO dao;
   
   public static MemberDAO getInstance()
   {
	   if(dao==null)
		   dao=new MemberDAO();
	   return dao;
   }
   public int idCheck(String id)
   {
	   int count=0;
	   try
	   {
		   conn=db.getConnection();
		   String sql="SELECT COUNT(*) FROM member "
				     +"WHERE id=?"; // xml
		   ps=conn.prepareStatement(sql);
		   ps.setString(1, id);
		   ResultSet rs=ps.executeQuery();
		   rs.next();
		   count=rs.getInt(1);
		   rs.close();
	   }catch(Exception ex)
	   {
		   ex.printStackTrace();
	   }
	   finally
	   {
		   db.disConnection(conn, ps);
	   }
	   return count;
   }
   // JSP => MyBatis (XML,Annotation+JPA)
   public List<ZipcodeVO> postFind(String dong)
   {
	   List<ZipcodeVO> list=
			   new ArrayList<ZipcodeVO>();
	   try
	   {
		   conn=db.getConnection();
		   String sql="SELECT zipcode,sido,gugun,dong,NVL(bunji,' ') "
				     +"FROM zipcode "
				     +"WHERE dong LIKE '%'||?||'%'";
		   ps=conn.prepareStatement(sql);
		   ps.setString(1, dong);
		   ResultSet rs=ps.executeQuery();
		   while(rs.next())
		   {
			  ZipcodeVO vo=new ZipcodeVO();
			  vo.setZipcode(rs.getString(1));
			  vo.setSido(rs.getString(2));
			  vo.setGugun(rs.getString(3));
			  vo.setDong(rs.getString(4));
			  vo.setBunji(rs.getString(5));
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
   public int postFindCount(String dong)
   {
	   int count=0;
	   try
	   {
		   conn=db.getConnection();
		   String sql="SELECT COUNT(*) "
				     +"FROM zipcode "
				     +"WHERE dong LIKE '%'||?||'%'";
		   ps=conn.prepareStatement(sql);
		   ps.setString(1, dong);
		   ResultSet rs=ps.executeQuery();
		   rs.next();
		   count=rs.getInt(1);
		   rs.close();
	   }catch(Exception ex)
	   {
		   ex.printStackTrace();
	   }
	   finally
	   {
		   db.disConnection(conn, ps);
	   }
	   return count;
   }
   /*
    *   <insert id="memberInsert" parameterType="MemberVO">
	    INSERT INTO member VALUES(
	      #{id}, 
	      #{pwd},
	      #{name},
	      #{sex},
	      #{birthday},
	      #{email},
	      #{post},
	      #{addr1},
	      #{addr2},
	      #{phone},
	      #{content},
	      'n',
	      SYSDATE
	    )
	    </insert>
    */
   // 회원가입 
   /*
    *   JDBC = DBCP = MyBatis 
    *   -----------   
    *   JSP = MVC = SpringBoot
    *   
    *   JavaScript (바닐라 JS) = Vue = React = Next 
    *   
    *   
    *   
    */
   public int memberInsert(MemberVO vo)
   {
	   int res=0;
	   try
	   {
		   conn=db.getConnection(); // ssf.openSession()
		   String sql="INSERT INTO member VALUES("
		   		+ "?,"
		   		+ "?,"
		   		+ "?,"
		   		+ "?,"
		   		+ "?,"
		   		+ "?,"
		   		+ "?,"
		   		+ "?,"
		   		+ "?,"
		   		+ "?,"
		   		+ "?,"
		   		+ "'n',"
		   		+ "SYSDATE"
		   		+ ")";
		   ps=conn.prepareStatement(sql);
		   // ?에 값을 채운다 
		   ps.setString(1, vo.getId());
		   ps.setString(2, vo.getPwd());
		   ps.setString(3, vo.getName());
		   ps.setString(4, vo.getSex());
		   ps.setString(5, vo.getBirthday());
		   
		   ps.setString(6, vo.getEmail());
		   ps.setString(7, vo.getPost());
		   ps.setString(8, vo.getAddr1());
		   ps.setString(9, vo.getAddr2());
		   ps.setString(10, vo.getPhone());
		   ps.setString(11, vo.getContent());
		   
		   res=ps.executeUpdate();
	   }catch(Exception ex)
	   {
		   ex.printStackTrace();
	   }
	   finally
	   {
		   db.disConnection(conn, ps); // session.close()
	   }
	   return res;
   }
   // 로그인 
   public String isLogin(String id,String pwd)
   {
	   String result="";
	   try
	   {
		   conn=db.getConnection();
		   String sql="SELECT COUNT(*) FROM member "
				     +"WHERE id=?";
		   ps=conn.prepareStatement(sql);
		   ps.setString(1, id);
		   ResultSet rs=ps.executeQuery();
		   rs.next();
		   int count=rs.getInt(1);
		   rs.close();
		   
		   if(count==0) // ID가 없는 경우 
		   {
			   result="NOID";
		   }
		   else // ID가 있는 경우 
		   {
			   sql="SELECT pwd,name,admin FROM member "
				  +"WHERE id=?";
			   ps=conn.prepareStatement(sql);
			   ps.setString(1, id);
			   rs=ps.executeQuery();
			   rs.next();
			   String db_pwd=rs.getString(1);
			   String name=rs.getString(2);
			   String admin=rs.getString(3);
			   rs.close();
			   
			   if(db_pwd.equals(pwd))
			   {
				   result="OK|"+name+"|"+admin;
				   // => WEB Session에 저장 
			   }
			   else
			   {
				   result="NOPWD";
			   }
		   }
	   }catch(Exception ex)
	   {
		   ex.printStackTrace();
	   }
	   finally
	   {
		   db.disConnection(conn, ps);
	   }
	   return result;
   }
}