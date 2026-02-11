package com.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/homepage")
public class HomePage extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("name");
		PrintWriter out = resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		out.println("<h1> Hello...."+name+"</h1>");
		out.println("<a href='addbook.html' target='_blank'><button>Add Book</button></a><br><br>");
		out.println("<a href='displaybyid.html' target='_blank'><button>Display Book by Id</button></a><br><br>");
		out.println("<a href='removebyid.html' target='_blank'><button>Remove Book by Id</button></a><br><br>");	
		out.println("<a href='updatebook.html' target='_blank'><button>Update Book by Id</button></a><br><br>");	
		out.println("<form action='displayall' method='get'><button>Display All Books</button></form><br><br>");				
		out.println("</body>");
		out.println("</html>");
	}
}
