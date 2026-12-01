package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class register_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>JSP Page</title>\n");
      out.write("        \n");
      out.write("        <style>\n");
      out.write("            .registercontainer{\n");
      out.write("                width: 100%;\n");
      out.write("                height: auto;\n");
      out.write("                text-align: center;\n");
      out.write("            }\n");
      out.write("        </style>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("    <!--    For now i am only showing how to insert value into the database from JSP SERVELT Designing responsive part will focus later -->\n");
      out.write("    <div class=\"registercontainer\">\n");
      out.write("        <form action=\"register\" method=\"post\">\n");
      out.write("            \n");
      out.write("            <label>Full Name</label><br/>\n");
      out.write("            <input type=\"text\" placeholder=\"Enter FullName\" name=\"fname\"><br/>\n");
      out.write("            \n");
      out.write("            <label>User Name</label><br/>\n");
      out.write("            <input type=\"text\" placeholder=\"Enter Username\" name=\"uname\"><br/>\n");
      out.write("            \n");
      out.write("            <label>Email</label><br/>\n");
      out.write("            <input type=\"text\" placeholder=\"Enter Mail\" name=\"email\"><br/>\n");
      out.write("            \n");
      out.write("            <label>Password</label><br/>\n");
      out.write("            <input type=\"password\" placeholder=\"Enter password\" name=\"paw\"><br/>\n");
      out.write("            \n");
      out.write("            <span style=\"display: none;\">Enter Minimum 8 character</span>\n");
      out.write("            \n");
      out.write("            <label>Confirm Password</label><br/>\n");
      out.write("            <input type=\"password\" placeholder=\"confirm your pass\" name=\"cofpaw\"><br/><br/>\n");
      out.write("                <span style=\"display: none;\">Both the password doesnt match</span>    \n");
      out.write("                \n");
      out.write("                <input type=\"submit\" value=\"REGISTER\"><br/>    \n");
      out.write("        </form>\n");
      out.write("    </div>\n");
      out.write("    </body>\n");
      out.write("</html>\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
