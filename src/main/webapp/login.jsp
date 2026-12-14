<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <% String msg=(String)request.getAttribute("msg"); %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>Login</title>

            <style>
                input,
                button {
                    display: block;
                    margin-bottom: 10px;
                }
            </style>

        </head>

        <body>

            <% if(msg !=null) { %>

                <p>
                    <%= msg %>
                </p>

                <% } %>

                    <form action="login" method="POST">

                        <label for="email">Email
                            Address</label>
                        <input type="email" id="email" name="email" required>

                        <label for="password">Password</label>
                        <input type="password" id="password" name="password" required>
                        </div>

                        <button type="submit">
                            Login
                        </button>

                        <a href="register">Register</a>

                    </form>



        </body>

        </html>