<%-- 
    Document   : login
    Created on : 29 Sep, 2024, 10:05:08 PM
    Author     : Lenovo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title> Login Form</title>
    </head>
   <body style="background-color: #f2f2f2; font-family: Arial;">

    <div style="width: 350px; margin: 100px auto; padding: 30px;
                background-color: white; border-radius: 10px;
                box-shadow: 0px 0px 10px gray;">

        <h2 style="text-align: center; color: blue;">
            Login Form
        </h2>
        
 <!--           for login we need username and password as i just take it from register for
                we need to change login part from action to login
 -->
 
            <form action="login" method="post">
                 
            <label>User Name</label><br/>
            <input id="username" type="text" placeholder="Enter Username" name="uname" required=""
            style="width: 100%; padding: 10px;
                          box-sizing: border-box; border: 1px solid gray;
                          border-radius: 5px;"> <br/>
            
            <label>Password</label><br/>
            <input id="password" type="text" placeholder="Enter password" name="psw" required=""
            style="width: 100%; padding: 10px;
                          box-sizing: border-box; border: 1px solid gray;
                          border-radius: 5px;"><br/><br/>
            
            <button type="submit" id="submit" value="LOGIN"
                    style="width: 100%; padding: 10px;
                           background-color: blue; color: white;
                           border: none; border-radius: 5px;
                           cursor: pointer;"> Login </button><br/>  
            <p style="text-align: center;">
                Don't have an account?
                <a href="register.jsp">Register</a>
            </p>
            
            </form>
    </div>
    </body>
</html>
