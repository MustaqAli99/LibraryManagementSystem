package com.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.http.HttpClient;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/removebook")
public class RemoveBook extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id=Integer.parseInt(req.getParameter("book_id"));
		String url = "jdbc:mysql://localhost:3306/library_management_system";
		String user = "root";
		String pass = "root";
		PrintWriter out = resp.getWriter();
		try {
		    Class.forName("com.mysql.cj.jdbc.Driver");

		    try(Connection connection = DriverManager.getConnection(url, user, pass);
		        PreparedStatement ps = connection.prepareStatement(
		            "DELETE FROM books where book_id=?")) {
		        ps.setInt(1, id);
		        int result=ps.executeUpdate();
		        if(result!=0)
		        		out.println("<h1>Book Deleted..</h1>");
		        else
		        		out.println("<h1>Invalid Book Id..</h1>");
		    }
		} catch(Exception e) {
		    e.printStackTrace();
		}
	}
}
