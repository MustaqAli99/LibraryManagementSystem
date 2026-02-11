package com.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class Login extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		PrintWriter out = resp.getWriter();
		RequestDispatcher dispatcher;
		String url = "jdbc:mysql://localhost:3306/library_management_system";
		String user="root";
		String pass="root";
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
		
		try(Connection connection = DriverManager.getConnection(url,user,pass);
				PreparedStatement preparedStatement = connection.prepareStatement("Select * from admin where email=?");
			)
		{
			preparedStatement.setString(1,email);
			ResultSet resultSet = preparedStatement.executeQuery();
			if(resultSet.next())
			{
				String dbPassword = resultSet.getString("password");
				if(dbPassword.equals(password))
				{
					String name=resultSet.getString("name");
					resp.sendRedirect("homepage?name="+name);
				}
				else {
					dispatcher=req.getRequestDispatcher("login.html");
					out.println("<h1> Incorrect Password..</h1>");
					dispatcher.include(req, resp);
				}
			}
			else {
				dispatcher=req.getRequestDispatcher("login.html");
				out.println("<h1> Email not found</h1>");
				dispatcher.include(req, resp);
			}
		}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
