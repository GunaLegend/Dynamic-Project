//package filter;
//
//import java.io.IOException;
//
//import jakarta.servlet.Filter;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.FilterConfig;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.ServletRequest;
//import jakarta.servlet.ServletResponse;
//import jakarta.servlet.annotation.WebFilter;
//import jakarta.servlet.http.HttpFilter;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//
///**
// * Servlet Filter implementation class AuthFilter
// */
//@WebFilter("/index.html")
//public class AuthFilter extends HttpFilter implements Filter {
//       
//    /**
//     * @see HttpFilter#HttpFilter()
//     */
//    public AuthFilter() {
//        super();
//        // TODO Auto-generated constructor stub
//    }
//
//	/**
//	 * @see Filter#destroy()
//	 */
//	public void destroy() {
//		// TODO Auto-generated method stub
//		System.out.println("Auth Filter destroyed");
//	}
//
//	/**
//	 * @see Filter#doFilter(ServletRequest, ServletResponse, FilterChain)
//	 */
//	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
//		// TODO Auto-generated method stub
//		// place your code here
//
//		System.out.println("Inside Auth Filter");
//		
//		HttpServletRequest httpRequest = (HttpServletRequest) request;
//		HttpSession session = httpRequest.getSession(false);
//		
//		HttpServletResponse httpResponse = (HttpServletResponse) response;
//		
//		if(session!=null) {
//			if(session.getAttribute("username")!=null) {
//				httpResponse.getWriter().append("<h1>Welcome " + session.getAttribute("username") + "</h1>");
//				}
//		}
//		// pass the request along the filter chain
//		chain.doFilter(request, response);
//		
//		System.out.println("Exiting Auth Filter");
//	}
//
//	/**
//	 * @see Filter#init(FilterConfig)
//	 */
//	public void init(FilterConfig fConfig) throws ServletException {
//		// TODO Auto-generated method stub
//		System.out.println("Auth Filter initialized");
//	}
//
//}
//
//
//
//
//
//
