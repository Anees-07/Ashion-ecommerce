package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class login_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("        <title> Login Form</title>\n");
      out.write("    </head>\n");
      out.write("   <body style=\"background-color: #f2f2f2; font-family: Arial;\">\n");
      out.write("\n");
      out.write("    <div style=\"width: 350px; margin: 100px auto; padding: 30px;\n");
      out.write("                background-color: white; border-radius: 10px;\n");
      out.write("                box-shadow: 0px 0px 10px gray;\">\n");
      out.write("\n");
      out.write("        <h2 style=\"text-align: center; color: blue;\">\n");
      out.write("            Login Form\n");
      out.write("        </h2>\n");
      out.write("        \n");
      out.write(" <!--           for login we need username and password as i just take it from register for\n");
      out.write("                we need to change login part from action to login\n");
      out.write(" -->\n");
      out.write(" \n");
      out.write("            <form action=\"login\" method=\"post\">\n");
      out.write("                 \n");
      out.write("            <label>User Name</label><br/>\n");
      out.write("            <input type=\"text\" placeholder=\"Enter Username\" name=\"uname\" required=\"\"\n");
      out.write("            style=\"width: 100%; padding: 10px;\n");
      out.write("                          box-sizing: border-box; border: 1px solid gray;\n");
      out.write("                          border-radius: 5px;\"> <br/>\n");
      out.write("            \n");
      out.write("            <label>Password</label><br/>\n");
      out.write("            <input id=\"password\" type=\"text\" placeholder=\"Enter password\" name=\"paw\"\n");
      out.write("            style=\"width: 100%; padding: 10px;\n");
      out.write("                          box-sizing: border-box; border: 1px solid gray;\n");
      out.write("                          border-radius: 5px;\"><br/><br/>\n");
      out.write("            \n");
      out.write("            <button type=\"submit\" id=\"submit\" value=\"LOGIN\"\n");
      out.write("                    style=\"width: 100%; padding: 10px;\n");
      out.write("                           background-color: blue; color: white;\n");
      out.write("                           border: none; border-radius: 5px;\n");
      out.write("                           cursor: pointer;\"> Login </button><br/>  \n");
      out.write("            <p style=\"text-align: center;\">\n");
      out.write("                Don't have an account?\n");
      out.write("                <a href=\"register.jsp\">Register</a>\n");
      out.write("            </p>\n");
      out.write("            \n");
      out.write("            </form>\n");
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
