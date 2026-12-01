
package Contoller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import java.sql.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet(name = "login", urlPatterns = {"/login"})
public class login extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
           
        }
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        
        //we need to request for both psrameter username and password from jsp to here to work futher
        
        String username = request.getParameter("uname");
        String password = request.getParameter("psw");
        
        //after this we need to create connection and proceed futher
        
        try{
            Connection con;
            
            Class.forName("com.mysql.jdbc.Driver");
            
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/","root","");
            
            System.out.println("connected login part"); //connection done now youre main work starts from here
            
            String sql = "select * from student.register where username=? and password=?";
            
            PreparedStatement ps = con.prepareStatement(sql);//this will run our query
            
            ps.setString(1, username);
            ps.setString(2, password);
            
            //after this we need DB Username and DB password to match from user input n databases
            
            String unameDB = "";
            String passDB = "";
            
            ResultSet rs = ps.executeQuery();
            
 //           we sre going to get whole database username n password inside while loop to match
            
            while(rs.next()){
                unameDB = rs.getString("username");
                passDB = rs.getString("password");
                
                System.out.println("Database username ::: "+unameDB);
                System.out.println("Database Password :: "+passDB);
            }
            
 //           after  getting this we need to add IF ELSE Block to match userinput from Databse values
            
            if(username.equals(unameDB) && password.equals(passDB)){
                System.out.println("inside IFF");
                
                RequestDispatcher rd = request.getRequestDispatcher("LoginSuccessful.jsp");
                rd.forward(request, response);
                
            }else{
                System.out.println("(INSIDE ELSE");
                RequestDispatcher rd = request.getRequestDispatcher("error.jsp");
                rd.forward(request, response);
                
            }   
        
        
        
            }catch(Exception e){
                System.out.println("Error from LOGIN PART : :"+e.getMessage());
            }
    }
    
}
