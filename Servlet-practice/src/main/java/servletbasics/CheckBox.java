package servletbasics;

import java.io.*;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class CheckBox extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Set response content type
	      response.setContentType("text/html");

	      PrintWriter out = response.getWriter();
	         
	      out.printf("Maths Flag: %s%n",request.getParameter("Math"));
	      out.print("<br/>");
	      out.printf("Physics Flag: %s%n",request.getParameter("Physics"));
	      out.print("<br/>");
	      out.printf("Chemistry Flag: %s%n",request.getParameter("Chemistry"));
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doGet(req, resp);
	}
}
