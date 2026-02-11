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

@WebServlet("/update")
public class UpdateAutomatic extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int bookId=Integer.parseInt(req.getParameter("book_id"));
		String url = "jdbc:mysql://localhost:3306/library_management_system";
		String user = "root";
		String pass = "root";
		PrintWriter out = resp.getWriter();
		try {
		    Class.forName("com.mysql.cj.jdbc.Driver");

		    try(Connection connection = DriverManager.getConnection(url, user, pass);
		        PreparedStatement ps = connection.prepareStatement(
		            "SELECT * FROM books WHERE book_id=?")) {

		        ps.setInt(1, bookId);
		        ResultSet resultSet = ps.executeQuery();
		        if(resultSet.next())
		        {
		        		int book_id = resultSet.getInt("book_id");
		        		String bookName=resultSet.getString("book_name");
		        		String authorName=resultSet.getString("author_name");
		        		String genre=resultSet.getString("genre");
		        		String result="Book[ Book_Id: "+bookId+", Book_Name: "+bookName+", Author_Name: "+authorName+", Genre: "+genre;
		        		out.println("<h1>"+result+"</h1>");
		   
					out.println("<html><body>");
			        out.println("<h2>Update Book</h2>");
			        out.println("<form action='updateauto' method='post'>");
			        out.println("<input type='hidden' name='book_id' value='"+bookId+"'>");
			        out.println("Book Name:");
			        out.println("<br>");
			        out.println("<input type='text' name='book_name' value='"+bookName+"'> <br>");
			        out.println("<br>");
			        out.println("Author Name:");
			        out.println("<br>");
			        out.println("<input type='text' name='author_name' value='"+authorName+"'> <br>");
			        out.println("<br>");
			        out.println("Genre:");
			        out.println("<br>");
			        out.println("<input type='text' name='book_genre' Value='"+genre+"'> <br>");
			        out.println("<br>");
			        out.println("<button type='submit'>Update</button>");
			        out.println("</form>");
			        out.println("</body></html>");
		        }
		}
	}
	 catch(Exception e) {
		e.printStackTrace();
	}
}
}