

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/logout")
public class LogoutServ extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		/*String name = request.getParameter("uname");
		String pass =request.getParameter("upass");*/
	
		Cookie c =new Cookie("uname", "");
		Cookie c1=new Cookie("upass", "");
		c.setMaxAge(0);
		c1.setMaxAge(0);
		
		response.addCookie(c);
		response.addCookie(c1);
		
		out.println("User logout ! go to <a href='/'>home</a><br>");
		
	
	
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
