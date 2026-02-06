package Sample;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class Table
 */
@WebServlet("/Firservlet")
public class Table extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Table() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String name = request.getParameter("name");
		String pass = request.getParameter("pass");
		String number = request.getParameter("number");
		if((name==null || name.length()== 0) ||!pass.equals("123")) {
			out.println("<a href=\"index.html\"> Try again ");
		}
		else {
		out.println("<h1> Welcome " +name+" to the table");
		int table = Integer.parseInt(number);
		out.println("<table style = \"font-size:42px; \"> ");
		
		for (int i=1; i<=10; i++) {
			out.println("<tr>");

			out.println("<td>" +i +"x"+ table +"="+ i*table+ "</td"); 
			out.println("</tr> ");

		}
		
//		out.println("</td>");
		out.println("</table> ");
		out.println("<a href=\"index.html\"> Back to login ");
	}
	}
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
