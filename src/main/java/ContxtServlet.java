import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class ContxtServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		ServletContext context = getServletContext();
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		out.println("<html><body>");
		out.println("<h2>Paramètres d'initialisation du contexte :</h2>");
		out.println("<ul>");
		String webmaster = context.getInitParameter("webmaster");
		String email = context.getInitParameter("email");
		out.println("<li>webmaster: " + webmaster + "</li>");
		out.println("<li>email: " + email + "</li>");
		out.println("</ul>");
		out.println("</body></html>");
	}
}
