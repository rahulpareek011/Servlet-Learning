package HttpReqResp;

import java.io.*;
import java.util.Enumeration;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class DisplayHeader extends HttpServlet{
	@Override
	public void init() throws ServletException {
		
	}
	
	//HttpServletRequest — this is everything the browser sends to our server
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		
		//1. CLIENT REQUEST SIDE
		out.println(req.getMethod());
		//getMethod(): gives which HTTP method used
		//Why important: Core of REST (GET vs POST vs PUT)
		//Used in filters, logging, security
		
		out.print("<br/>");
		
		out.println(req.getRequestURI());
		//getRequestURI() : Path after domain
		//Used in routing & security filters
		
		out.print("<br/>");
		
		out.println(req.getQueryString());
		//getQueryString: gives Data after ? eg. ?q=java&page=2
		
		//b. HTTP HEADERS
		out.println("<html><body>\n<table width = \"100%\" border = \"1\" align = \"center\">\n" +
		         "<tr bgcolor = \"#949494\">\n" +
		         "<th>Header Name</th><th>Header Value(s)</th>\n"+
		         "</tr>\n"
				);
		Enumeration hnames = req.getHeaderNames();
		while(hnames.hasMoreElements()) {
			String paramName = (String)hnames.nextElement();
			out.print("<tr><td>"+ paramName+"</td>\n");
			String paramValue = req.getHeader(paramName);
			out.print("<td>"+ paramValue+"</td></tr>\n");
		}
		out.println("</table>\n</body></html>");
		
		/*
		 Common headers you MUST know:
			Header				Purpose
			User-Agent			Browser info
			Authorization		JWT / Basic auth
			Content-Type		JSON / form
			Accept				Response format
			Cookie				Session tracking 
		*/
		
		out.print("<br/>");
		
		//C. Body & Content (POST / JSON)
		
		out.print(req.getContentType());
		
		out.print("<br/>");
		
		//getReader(): Used for JSON input
		BufferedReader br = req.getReader(); //Foundation of REST APIs
		
		
		//d. Client Info (imp)
		//getRemoteAddr()
		out.print(req.getRemoteAddr());//used for IP logging, security
		
		out.print("<br/>");
		//getSession()
		HttpSession session = req.getSession();//used for Authentication, login systems
		
		
		out.print("<br/>");
		out.print("<br/>");
		
//==========================================================================================	
		
		//2 SERVER RESPONSE SIDE-
		//(HttpServletResponse) — Everything our server sends back to the browser
		resp.setStatus(200);//Sets the status code for this response
		//better approach -> resp.sendError(401,"Unauthorized"); // REST API Standard
		//Sends an error response to the client using the specified status.
		
		//B. Response Headers
		//resp.setContentType("application/json"); //Sets the content type of the response being sent to the client, if the response has not been committed yet.
		resp.setHeader("Cache-Control", "no-cache");//Sets a response header with the given name and value.
		//used in Security, caching, CORS
		
		/*
		 Important response headers:
			Header					Purpose
			->Content-Type			Response format
			->Set-Cookie			Session
			->Cache-Control			Performance
			->Access-Control-
			Allow-Origin			CORS 
		*/
		
		
		//C. Response Body (OUTPUT)
		//getWriter()
		//PrintWriter out = response.getWriter();
		//out.println("Hello Client");


		//For: HTML, JSON, Text
		
		//getOutputStream()- Used for files, images, PDFs
		//ServletOutputStream os = response.getOutputStream();
		
		/*
		D. Redirect & Navigation
		
		=> sendRedirect(String location)
		response.sendRedirect("login.jsp"); -> Client-side redirect,URL changes
		
		
		=> RequestDispatcher.forward()
		request.getRequestDispatcher("home.jsp").forward(request, response); -> Server-side, URL remains same
		
		DIFFERENCE
		Forward			Redirect
		Server-side		Client-side
		Same request	New request
		Fast			Slower
		URL unchanged	URL changes
		*/
	}
	
	@Override
	public void destroy() {
		
	}

}
/*
 Explaination- When a browser requests for a web page, it sends lot of information to the web server
 which cannot be read directly because this information travel as a part of header of HTTP request.
 */
;