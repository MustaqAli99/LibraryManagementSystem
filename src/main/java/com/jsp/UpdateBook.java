package com.jsp;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/updatebook")
public class UpdateBook extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int bookId=Integer.parseInt(req.getParameter("book_id"));
		String bookName=req.getParameter("book_name");
		String authorName=req.getParameter("author_name");
		String bookGenre=req.getParameter("book_genre");
		PrintWriter out = resp.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/library_management_system";
			String user="root";
			String pass="root";
			try(Connection connection=DriverManager.getConnection(url, user, pass);
					PreparedStatement preparedStatement = connection.prepareStatement("UPDATE books SET book_name=?,author_name=?,genre=? WHERE book_id=?");
					){
				preparedStatement.setString(1, bookName);
				preparedStatement.setString(2, authorName);
				preparedStatement.setString(3, bookGenre);
				preparedStatement.setInt(4, bookId);
				int result=preparedStatement.executeUpdate();
				if(result!=0)
				{
					out.println("<h1>Book Updated..</h1>");
				}
				else {
					out.println("<h1>Wrong book Id entered...</h1>");
				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
