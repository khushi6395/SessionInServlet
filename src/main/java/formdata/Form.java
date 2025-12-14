package formdata;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
public class Form extends HttpServlet{
	public void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException{
 
		HttpSession session=req.getSession();

      String data = req.getParameter("data");
      String step = (String) session.getAttribute("step");
      if(step==null)
      {
    	  session.setAttribute("name", data);
          session.setAttribute("step", "age");
          showForm(res, "Enter Age");
      } else if (step.equals("age")) {
      	  session.setAttribute("age", data);
          session.setAttribute("step", "phnno");
          showForm(res, "Enter phone no");
      } else if (step.equals("phnno")) {
          session.setAttribute("phnno", data);
          session.setAttribute("step", "address");
          showForm(res, "Enter Address");
      } else if (step.equals("address")) {
          session.setAttribute("address", data);
          showSummary(res, session);

      }
      }  
      
	
	private void showForm(HttpServletResponse response,String label)

		   throws IOException {
		        PrintWriter out = response.getWriter();
		        response.setContentType("text/html");
		        out.println("<html><body>");
		        out.println("<form action='form' method='post'>");
		        out.println("<label>" + label + ":</label><br>");
		        out.println("<input type='text' name='data'><br><br>");
		        out.println("<input type='submit' value='Go'>");
		        out.println("</form></body></html>");
		    }
	
private void showSummary(HttpServletResponse response, HttpSession session)
        throws IOException {
    PrintWriter out = response.getWriter();
    response.setContentType("text/html");
    out.println("<html><body><h2>Thank You!</h2>");
    out.println("<p>Name: " + session.getAttribute("name") + "</p>");
    out.println("<p>Age: " + session.getAttribute("age") + "</p>");
    out.println("<p>Phone no " + session.getAttribute("phnno") + "</p>");
    out.println("<p>Address: " + session.getAttribute("address") + "</p>");
    out.println("</body></html>");
}
}
