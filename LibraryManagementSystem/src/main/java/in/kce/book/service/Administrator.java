package in.kce.book.service;

import in.kce.book.bean.BookBean;
import in.kce.book.dao.BookDAO;

public class Administrator {
	public String addBook(BookBean bookBean) {
			if(bookBean==null||bookBean.getBookName().isEmpty()
					||bookBean.getIsbn().isEmpty()
					||(bookBean.getBookType()!='G' && bookBean.getBookType()!='T')
					||bookBean.getCost()<=0||bookBean.getAuthor().getAuthorName().isEmpty()
					||bookBean.getAuthor() == null
) {
				return "INVALID";
			}
				
			BookDAO bookdao=new BookDAO();
			int inserted=bookdao.createBook(bookBean);
			if(inserted==1) 
				return "SUCCESS";
			return "FAILURE";
	}
	
	public BookBean viewBook(String isbn) {
		if(isbn==null) return null;

		BookDAO bookdao=new BookDAO();
		return bookdao.fetchBook(isbn);
	}

}
