
package Contoller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.*;
import javax.servlet.RequestDispatcher;

@WebServlet(name = "register", urlPatterns = {"/register"})
public class register extends HttpServlet {

   
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
           
        }
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
      

   
    
    
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
          PrintWriter out = response.getWriter();
        
        //how here we need to add JDBC connection and take values from jsp and insert itinto our database
        
        String fullname = request.getParameter("fname");
        String username = request.getParameter("uname");
        String email = request.getParameter("email");
        String password = request.getParameter("psw");
        String confirmpass = request.getParameter("cnfpsw");
        
        //here we are taking user enter values from jsp and with the help of this servelt we are able to insert it into the dtabase
        
        
        try{
            
            Connection con;
            
            Class.forName("com.mysql.jdbc.Driver");
                    
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/","root","");
            
            System.out.println("connected");
            
            String sql = "insert into student.register (fullname,username,email,password,confirmpass) values(?,?,?,?,?)";
            
            PreparedStatement ps = con.prepareStatement(sql);
            
            ps.setString(1, fullname);
            ps.setString(2, username);
            ps.setString(3, email);
            ps.setString(4, password);
            ps.setString(5, confirmpass);
            
            ps.executeUpdate();
            
            RequestDispatcher rd = request.getRequestDispatcher("index.html");
            rd.forward(request, response);
            
            
        }catch(Exception e) {
                System.out.println("ERROR : :"+e.getMessage());
        }
       
    
    }

    
    
    
    
    
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
