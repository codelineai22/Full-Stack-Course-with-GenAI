

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/page01")
public class PageServ01 extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		/*String name = request.getParameter("uname");
		String pass =request.getParameter("upass");*/
		
		Cookie ck[]=request.getCookies();
		
		String name = ck[0].getValue();
		String pass = ck[1].getValue();
		
		out.println("Welcome to Page 01 user : "+name+" "+pass+" <a href='logout'>logout</a><br>");
		
		out.println("<a href='profile'>go to profile</a><br>");
		out.println("<a href='page02'>go to page02</a><br>");
		out.println("<a href='page03'>go to page03</a><br>");
		out.println("<a href='page04'>go to page04</a><br>");
		

	
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
