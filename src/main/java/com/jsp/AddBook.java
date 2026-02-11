package com.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/addbook")
public class AddBook extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String bookName=req.getParameter("book_name");
		String authorName=req.getParameter("author_name");
		String genre=req.getParameter("genre");
		
		String url = "jdbc:mysql://localhost:3306/library_management_system";
		String user = "root";
		String pass = "root";
		try {
		    Class.forName("com.mysql.cj.jdbc.Driver");

		    try(Connection connection = DriverManager.getConnection(url, user, pass);
		        PreparedStatement ps = connection.prepareStatement(
		            "INSERT INTO books(book_name,author_name,genre) VALUES(?,?,?)")) {

		        ps.setString(1, bookName);
		        ps.setString(2, authorName);
		        ps.setString(3, genre);
		        
		        ps.executeUpdate();
		        PrintWriter out = resp.getWriter();
		        out.println("<h1> Book Added </h1>");
		    }
		} catch(Exception e) {
		    e.printStackTrace();
		}

	}
}
