package in.kce.book.servlets;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.kce.book.bean.AuthorBean;
import in.kce.book.bean.BookBean;
import in.kce.book.dao.AuthorDAO;
import in.kce.book.service.Administrator;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String operation = request.getParameter("operation");
		if (operation.equals("AddBook")) {
			String result = addBook(request);
			if (result.equals("SUCCESS")) {
				response.sendRedirect("Menu.html");
			} else if (result.equals("INVALID")) {
				response.sendRedirect("Invalid.html");
			}

			else if (result.equals("FAILURE")) {
				response.sendRedirect("Failure.html");
			}
		} else if (operation.equals("Search")) {
			String isbn = request.getParameter("isbn");
			BookBean bookBean = viewBook(isbn);
			if (bookBean == null) {
				response.sendRedirect("Invalid.html");
			} else {
				request.getSession().setAttribute("book", bookBean);
				RequestDispatcher rd = request.getRequestDispatcher("ViewServlet");
				rd.forward(request, response);
			}
		}
	}

	public String addBook(HttpServletRequest request) {

		// Get form data from request object ref
		String isbn = request.getParameter("isbn");
		String bookName = request.getParameter("bookName");
		String bookType = request.getParameter("bookType");
		String authorName = request.getParameter("authorName");
		String cost = (request.getParameter("cost"));

		// Create BookBean object and assign form data via setter methods
		BookBean bookBean = new BookBean();
		bookBean.setIsbn(isbn);
		bookBean.setBookName(bookName);
		bookBean.setBookType(bookType.charAt(0));
		bookBean.setCost(Float.parseFloat(cost));
		bookBean.setAuthor(new AuthorDAO().getAuthor(authorName));
		
	    AuthorDAO adao = new AuthorDAO();
	    AuthorBean author = adao.getAuthor(authorName);

	    if (author == null) {
	        return "INVALID";
	    }

	    bookBean.setAuthor(author);


		// Invoke addBook method of Administrator class
		String result = new Administrator().addBook(bookBean);
		return result;
	}

	public BookBean viewBook(String isbn) {
		Administrator admin = new Administrator();
		return admin.viewBook(isbn);
	}

}
