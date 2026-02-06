package Session;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Servlet implementation class session
 */@WebServlet("/session")
 public class session extends HttpServlet {

	    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        HttpSession session = request.getSession(false);

	        if (session == null) {
	            response.sendRedirect("index.html");
	            return;
	        }

	        String name = (String) session.getAttribute("username");
	        String password = (String) session.getAttribute("password");
	        
	        try {
				if (Dao.UserDao.get(name, password)) {
				    response.getWriter().println("<h1>Welcome " + name + "</h1>");
				} else {
				    response.getWriter().println("<h1>Username missing</h1>");
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }
	}
