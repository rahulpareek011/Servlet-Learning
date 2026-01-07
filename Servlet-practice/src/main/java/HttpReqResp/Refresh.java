package HttpReqResp;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Calendar;
import java.util.GregorianCalendar;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Refresh extends HttpServlet {
	@Override
	public void init() throws ServletException {
		
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setIntHeader("Refresh", 5);//reload the page after 5 second and overwrites header details with new one
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		
		//printing time
		String am_pm;
		Calendar cal = new GregorianCalendar();
		int hour = cal.get(cal.HOUR);
		int min = cal.get(cal.MINUTE);
		int sec = cal.get(cal.SECOND);
		
		if(cal.get(cal.AM_PM)==0) {
			am_pm = "AM";
		}else {
			am_pm = "PM";
		}
		
		String CT = hour+":"+min+":"+sec+" "+am_pm;
		out.print(CT);
	}
	
	@Override
	public void destroy() {
		
	}
}
