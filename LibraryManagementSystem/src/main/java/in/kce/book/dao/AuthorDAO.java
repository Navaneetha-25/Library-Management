package in.kce.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import in.kce.book.bean.AuthorBean;
import in.kce.book.util.DBUtil;

public class AuthorDAO {
	
	public AuthorBean getAuthor(int authorCode) {
		Connection connection=DBUtil.getDBConnection();
		try {
			String q1="SELECT * FROM Author_Tbl WHERE Author_code=?";
			PreparedStatement ps=connection.prepareStatement(q1);
			ps.setInt(1,authorCode);
			ResultSet rs=ps.executeQuery();
			
			if(rs.next()) {
				AuthorBean authorbean=new AuthorBean();				
				authorbean.setAuthorCode(rs.getInt(1));
				authorbean.setAuthorName(rs.getString(2));
				authorbean.setContactNo(rs.getLong(3));
				return authorbean;
			}else {
				return null;
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public AuthorBean getAuthor(String authorName) {
		Connection connection=DBUtil.getDBConnection();
		try {
			String q1="SELECT * FROM Author_Tbl WHERE Author_name=?";
			PreparedStatement ps=connection.prepareStatement(q1);
			ps.setString(1,authorName);
			ResultSet rs=ps.executeQuery();
			
			if(rs.next()) {
				AuthorBean authorbean=new AuthorBean();				
				authorbean.setAuthorCode(rs.getInt(1));
				authorbean.setAuthorName(rs.getString(2));
				authorbean.setContactNo(rs.getLong(3));
				return authorbean;
			}else {
				return null;
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}
