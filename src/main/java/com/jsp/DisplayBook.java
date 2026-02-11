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

@WebServlet("/displaybook")
public class DisplayBook extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id=Integer.parseInt(req.getParameter("book_id"));
		String url = "jdbc:mysql://localhost:3306/library_management_system";
		String user = "root";
		String pass = "root";
		PrintWriter out = resp.getWriter();
		try {
		    Class.forName("com.mysql.cj.jdbc.Driver");

		    try(Connection connection = DriverManager.getConnection(url, user, pass);
		        PreparedStatement ps = connection.prepareStatement(
		            "SELECT * FROM books WHERE book_id=?")) {

		        ps.setInt(1, id);
		        ResultSet resultSet = ps.executeQuery();
		        if(resultSet.next())
		        {
		        		int bookId = resultSet.getInt("book_id");
		        		String bookName=resultSet.getString("book_name");
		        		String authorName=resultSet.getString("author_name");
		        		String genre=resultSet.getString("genre");
		        		String result="Book[ Book_Id: "+bookId+", Book_Name: "+bookName+", Author_Name: "+authorName+", Genre: "+genre;
		        		out.println("<h1>"+result+"</h1>");
		        }
		        else
		        {
		        		out.println("<h1>Invalid Book Id..</h1>");
		        }
		    }
		} catch(Exception e) {
		    e.printStackTrace();
		}

	}
}
