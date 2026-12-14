

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/page02")
public class PageServ02 extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		/*String name = request.getParameter("uname");
		String pass =request.getParameter("upass");*/
		
		Cookie ck[]=request.getCookies();
		
		if(ck != null)
		{
		String name = ck[0].getValue();
		String pass = ck[1].getValue();
		
		out.println("Welcome to Page 02 user : "+name+" "+pass+"<br>");
		
		out.println("<a href='profile'>go to profile</a><br>");
		out.println("<a href='page01'>go to page01</a><br>");
		out.println("<a href='page03'>go to page03</a><br>");
		out.println("<a href='page04'>go to page04</a><br>");
		}
		else
		{
			response.sendRedirect("index.html");
			
		}
		

	
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
