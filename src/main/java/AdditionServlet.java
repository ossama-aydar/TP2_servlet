import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class AdditionServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		showForm(resp, "", "", "");
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String a = req.getParameter("a");
		String b = req.getParameter("b");
		String message = "";
		try {
			int sum = Integer.parseInt(a) + Integer.parseInt(b);
			message = "Résultat : " + sum;
		} catch (NumberFormatException e) {
			message = "Merci de saisir des nombres valides.";
		}
		showForm(resp, a, b, message);
	}

	private void showForm(HttpServletResponse resp, String a, String b, String message) throws IOException {
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		out.println("<html><body>");
		out.println("<h2>Addition de deux nombres</h2>");
		out.println("<form method='post' action='AdditionServlet'>");
		out.println("Nombre 1: <input type='text' name='a' value='" + (a == null ? "" : a) + "'/> <br/>");
		out.println("Nombre 2: <input type='text' name='b' value='" + (b == null ? "" : b) + "'/> <br/>");
		out.println("<input type='submit' value='Additionner'/>");
		out.println("</form>");
		if (!message.isEmpty()) {
			out.println("<p>" + message + "</p>");
		}
		out.println("</body></html>");
	}
}
