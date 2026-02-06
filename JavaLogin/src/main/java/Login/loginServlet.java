package Login;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

/**
 * Servlet implementation class loginServlet
 */
@WebServlet("/loginServlet")
public class loginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userName = request.getParameter("UserName");
        String password = request.getParameter("UserPassword");

        try {
			if (Dao.UserDao.get(userName, password)) {

			    request.setAttribute("UserName", userName);
			    RequestDispatcher rd = request.getRequestDispatcher("Success.jsp");
			    rd.forward(request, response);

			} else {
			    RequestDispatcher rd = request.getRequestDispatcher("index.html");
			    rd.include(request, response);
			}
		} catch (SQLException | ServletException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }

}
