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

@WebServlet("/displayall")
public class DispalyAllBooks extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = "jdbc:mysql://localhost:3306/library_management_system";
		String user = "root";
		String pass = "root";
		PrintWriter out = resp.getWriter();
		try {
		    Class.forName("com.mysql.cj.jdbc.Driver");

		    try(Connection connection = DriverManager.getConnection(url, user, pass);
		        PreparedStatement ps = connection.prepareStatement(
		            "SELECT * FROM books")) {
		        ResultSet resultSet = ps.executeQuery();
		        out.println("<html>");
		        out.println("<body>");

		        out.println("<table style='font-size: 20px; border: 1px solid black;text-align: center;'>");
		        out.println("<tr>");
		        out.println("<th>Book_ID</th>");
		        out.println("<th>Book_Name</th>");
		        out.println("<th>Author_Name</th>");
		        out.println("<th>Book_Genre</th>");
		        out.println("<th>Actions</th>");
		        out.println("</tr>");
		        while(resultSet.next())
		        {
		        	  out.println("<tr>");
		              out.println("<td>"+resultSet.getInt("book_id")+"</td>");
		              out.println("<td>"+resultSet.getString("book_name")+"</td>");
		              out.println("<td>"+resultSet.getString("author_name")+"</td>");
		              out.println("<td>"+resultSet.getString("genre")+"</td>");
		              out.println("<td>");
		              out.println("<form action='deleteauto' method='post' style='display:inline;'><input type='hidden' name='book_id' value="+resultSet.getInt("book_id")+"><button>Delete</button></form>");
		              out.println("<form action='update' method='post' style='display:inline;'><input type='hidden' name='book_id' value="+resultSet.getInt("book_id")+"><button>Update</button></form>");
		              out.println("</td>");
		              out.println("</tr>");
		        }
		        out.println("</table>");
		        out.println("</body>");
		        out.println("</html>");
		        
		    }
		} catch(Exception e) {
		    e.printStackTrace();
		}
	}
}
