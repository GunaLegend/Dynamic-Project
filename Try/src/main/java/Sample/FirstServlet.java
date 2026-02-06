package Sample;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.apache.catalina.filters.ExpiresFilter.XHttpServletResponse;

/**
 * Servlet implementation class FirstServlet
 */
@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FirstServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		
		out.println("<title> first servlet </title> <h2> another line</h2> <br> <hr>");
//		out.println("Server time is:" + LocalDateTime.now());
		out.println(new java.util.Date());
		out.println("<h1> From the ide first servlet </h1>");
		String par = req.getParameter("number");
		int table = Integer.parseInt(par);
		out.println("<table style = \"font-size:210px; \"> ");
		
		for (int i=1; i<=10; i++) {
			out.println("<tr>");

			out.println("<td>" +i +"x"+ table +"="+ i*table+ "</td"); 
			out.println("</tr> ");

		}
		
//		out.println("</td>");
		out.println("</table> ");
		
		
//		for(int i =)
		
		
	}
	protected void doPost(HttpServletRequest res , HttpServletResponse req) throws ServletException, IOException {
		
	}

}
