

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/test")
public class MyServ01 extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		String name = request.getParameter("uname");
		String pass =request.getParameter("upass");
		
		//out.println("welcome to servlet : <b>"+name+"</b> "+pass);
		
		if(!name.equals("")&& pass.equals("admin"))
		{
		    RequestDispatcher rd=request.getRequestDispatcher("profile");
			rd.forward(request, response);
			
			//response.sendRedirect("https://www.asterisc.in/career/");
			
			//out.println("<a href='profile'>go to profile</a> ");
		}
		else
		{
			RequestDispatcher rd=request.getRequestDispatcher("index.html");
			rd.include(request, response);
			out.print("<br><p style='color:red'>Wrong user name or password, Try again!</p>");

			
		}
		
	
	}

}
