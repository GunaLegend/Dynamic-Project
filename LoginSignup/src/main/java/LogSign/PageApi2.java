package LogSign;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;


/**
 * Servlet implementation class PageApi2
 */
@WebServlet("/PageApi2")
public class PageApi2 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public PageApi2() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		doGet(request, response);
//		response.setContentType("json");
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		boolean che;

		try {
			 che = Dao.UserDao.get(email,password);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			che = false;
		}
		if(che==true) {
		out.write("<p>Log in successfully</p>");
		out.write("<a href=\"index.html\"> Click to sign in page </a> ");
	}
		
		
		else {
			out.write("<p>Log in failed</p>");
			out.write("<a href=\"form2.html\"> Click to log in page ");
		}
		}

}
