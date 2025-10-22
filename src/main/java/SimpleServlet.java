import jakarta.servlet.*;
import java.io.*;

public class SimpleServlet implements Servlet {
	private ServletConfig config;

	@Override
	public void init(ServletConfig config) throws ServletException {
		this.config = config;
	}

	@Override
	public ServletConfig getServletConfig() {
		return config;
	}

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		out.println("<html><body>");
		out.println("<h1>L'etude des servlet in JEE</h1>");
		out.println("</body></html>");
	}

	@Override
	public String getServletInfo() {
		return "SimpleServlet";
	}

	@Override
	public void destroy() {
	}
}
