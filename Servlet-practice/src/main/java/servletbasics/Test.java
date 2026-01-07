package servletbasics;

//Import required java libraries
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Test extends HttpServlet{
	public String message;
	@Override
	public void init() throws ServletException {
		System.out.println("Server started");
		message = "Hello world";
	}
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		out.println("<h1>"+message+"</h1>");
	}
	
	@Override
	public void destroy() {
		
	}

}
