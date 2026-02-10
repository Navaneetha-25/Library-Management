package in.kce.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import in.kce.book.bean.BookBean;
import in.kce.book.util.DBUtil;

public class BookDAO {
	public int createBook(BookBean bookBean) {
		Connection connection=DBUtil.getDBConnection();
		try {
			String q="INSERT INTO Book_Tbl VALUES (?,?,?,?,?)";
			PreparedStatement ps=connection.prepareStatement(q);
			ps.setString(1, bookBean.getIsbn());
			ps.setString(2,bookBean.getBookName());
			ps.setString(3,String.valueOf(bookBean.getBookType()));
			ps.setInt(4, bookBean.getAuthor().getAuthorCode());
			ps.setFloat(5,bookBean.getCost());
			int rows=ps.executeUpdate();
			if(rows>0) {
				return 1;
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return 0;
	}
	
	public BookBean fetchBook(String isbn) {
		//this method receives an isbn and it should fetch the corresponding book details from book_tbl,author_tbl and should return the corresponding bookbean obj. Note:for the given isbn number, it should fetch the corresponding author details from author_tbl. the funct may use getxxx() methods present in the authordao class to fetch those details . the bookbean obj should be initialized with respectve author details and retur that onj.
		Connection connection=DBUtil.getDBConnection();
		try {
			String q1="SELECT * FROM Book_Tbl WHERE ISBN=?";
			//String q1="SELECT a.Author_code,a.Author_name,a.Contact_no,b.ISBN,b.Book_title,b.Book_type,b.Book_cost FROM Book_Tbl b JOIN Author_Tbl a ON b.Author_code=a.Author_code WHERE b.ISBN=?";
		    PreparedStatement ps=connection.prepareStatement(q1);
		    ps.setString(1,isbn);
		    ResultSet rs=ps.executeQuery();
		    if(rs.next()) {
		    	BookBean bookBean=new BookBean();
		    	bookBean.setIsbn(rs.getString(1));//4
		    	bookBean.setBookName(rs.getString(2));//5
		    	bookBean.setBookType(rs.getString(3).charAt(0));//6
		    	bookBean.setAuthor(new AuthorDAO().getAuthor(rs.getInt(4)));//7
		    	bookBean.setCost(rs.getFloat(5));
		    	return bookBean;
		    }
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}
