package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class display_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("text/html; charset=UTF-8");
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
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <title>Profile Details</title>\n");
      out.write("    <style>\n");
      out.write("        * { margin:0; padding:0; box-sizing: border-box;  }\n");
      out.write("\n");
      out.write("        body {\n");
      out.write("            font-family: Times New Roman, serif; \n");
      out.write("            min-height: 100vh;\n");
      out.write("            background-image: url(\"images/uitm.jpg\");\n");
      out.write("            background-size: cover;\n");
      out.write("            background-position: center;\n");
      out.write("            background-repeat: no-repeat;\n");
      out.write("            display: flex;\n");
      out.write("            justify-content: center;\n");
      out.write("            align-items: center;\n");
      out.write("            padding: 20px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .logo {\n");
      out.write("            position: absolute;\n");
      out.write("            top: 20px;\n");
      out.write("            left: 50%;\n");
      out.write("            transform: translateX(-50%);\n");
      out.write("            font-size: 32px;\n");
      out.write("            color: black;\n");
      out.write("            font-weight: bold;\n");
      out.write("            text-shadow: 2px 2px 8px rgba(0,0,0,0.7);\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .profile-box {\n");
      out.write("            width: 100%;\n");
      out.write("            max-width: 560px;\n");
      out.write("            background: rgba(255,255,255,0.95);\n");
      out.write("            padding: 25px;\n");
      out.write("            border-radius: 12px;\n");
      out.write("            box-shadow: 0 0 20px rgba(0,0,0,0.3);\n");
      out.write("            border: 6px groove #666;\n");
      out.write("        }\n");
      out.write("        .intro-box {          \n");
      out.write("           width: 100%;\n");
      out.write("          height: 12px;\n");
      out.write("           border-radius: 8px;\n");
      out.write("           margin: 10px 0 20px 0;\n");
      out.write("          font-size: 20px;\n");
      out.write("       }\n");
      out.write("        h2 {\n");
      out.write("            text-align: center;\n");
      out.write("            color: #302b2b;\n");
      out.write("            margin-bottom: 25px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .label {\n");
      out.write("            font-weight: bold;\n");
      out.write("            color: #333;\n");
      out.write("        }\n");
      out.write("        \n");
      out.write("        .line {\n");
      out.write("          width: 100%;\n");
      out.write("          height: 12px;\n");
      out.write("          background: #b3b1b1;\n");
      out.write("          border-radius: 8px;\n");
      out.write("           margin: 10px 0 20px 0;\n");
      out.write("        }       \n");
      out.write("        p {\n");
      out.write("            margin-bottom: 12px;\n");
      out.write("            font-size: 20px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .intro {\n");
      out.write("            background: #aba7a7;\n");
      out.write("            padding: 10px;\n");
      out.write("            border-radius: 6px;\n");
      out.write("            font-size: 20px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        @media (max-width: 600px) {\n");
      out.write("            .profile-box { width: 90%; padding: 20px; }\n");
      out.write("            .logo { font-size: 24px; }\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <div class=\"logo\">UITM Student Profile</div>\n");
      out.write("    <div class=\"profile-box\">\n");
      out.write("        <h2>Your Profile</h2>\n");
      out.write("        <div class=\"line\"></div>\n");
      out.write("        <p><span class=\"label\">Name :</span> ");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${name}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("</p>\n");
      out.write("        <p><span class=\"label\">Student ID :</span> ");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${studentId}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("</p>\n");
      out.write("        <p><span class=\"label\">Program :</span> ");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${program}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("</p>\n");
      out.write("        <p><span class=\"label\">Email:</span> ");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${email}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("</p>\n");
      out.write("        <p><span class=\"label\">Hobbies :</span> ");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${hobbies}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("</p>\n");
      out.write("        <p><span class=\"label\">Self Introduction :</span> ");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${intro}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("</p>\n");
      out.write("        <div class=\"line\"></div>\n");
      out.write("    </div>\n");
      out.write("</body>\n");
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
