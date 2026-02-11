package com.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/signup")
public class SignUp extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		String name = req.getParameter("name");
		long number = Long.parseLong(req.getParameter("number"));
		
		String url = "jdbc:mysql://localhost:3306/library_management_system";
		String user = "root";
		String pass = "root";

		try {
		    Class.forName("com.mysql.cj.jdbc.Driver");

		    try(Connection connection = DriverManager.getConnection(url, user, pass);
		        PreparedStatement ps = connection.prepareStatement(
		            "INSERT INTO admin(email,password,name,number) VALUES(?,?,?,?)")) {

		        ps.setString(1, email);
		        ps.setString(2, password);
		        ps.setString(3, name);
		        ps.setLong(4, number);

		        ps.executeUpdate();
		    }

		    resp.sendRedirect("login.html?msg=Login Successful..");
		} catch(Exception e) {
		    e.printStackTrace();
		}

	}
}
