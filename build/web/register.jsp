<%-- 
    Document   : register
    Created on : 22 Sep, 2024, 10:02:05 PM
    Author     : Lenovo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link rel="stylesheet"type="text/css" href="Style.css"
        
    </head>
    <body>
    <!--    For now i am only showing how to insert value into the database from JSP SERVELT Designing responsive part will focus later -->
    <div class="container">
        <form class="register-form" action="register" method="post">
            
            <h2>Create Account</h2>
            <p>Register to get started</p>
            
            <label>Full Name</label><br/>
            <input type="text" placeholder="Enter FullName" name="fname" required=""><br/>
            
            <label>User Name</label><br/>
            <input type="text" placeholder="Enter Username" name="uname" required=""><br/>
            
            <label>Email</label><br/>
            <input type="text" placeholder="Enter Mail" name="email" required=""><br/>
            
            <label>Password</label><br/>
            <input type="password" placeholder="Enter password" name="psw" required=""><br/>
            
            <span style="display: none;">Enter Minimum 8 character</span>
            
            <label>Confirm Password</label><br/>
            <input type="password" placeholder="confirm your pass" name="cnfpsw" required=""> <br/><br/>
                <span style="display: none;">Both the password doesnt match</span>    
                
                <button input type="submit" value="REGISTER"> REGISTER</button><br/>   
                
                <div class ="login-link">Already have an account? <a href="login.jsp">Login</a>
        </form>
    </div>
    </body>
</html>
