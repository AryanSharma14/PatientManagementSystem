<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ page import="java.util.List" %>
        <%@ page import="model.Patient" %>
            <% Patient p=(Patient)request.getAttribute("patientdetails");
                response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate" );
                response.setHeader("Pragma", "no-cache" ); response.setDateHeader("Expires", 0); %>
                <!DOCTYPE html>
                <html>

                <head>
                    <meta charset="UTF-8">
                    <title>Update</title>
                    <style>
                        /* input,
                        select,
                        textarea,
                        form button {
                            display: block;
                            margin-bottom: 10px;
                            margin-top: 5px
                        } */

                        form {
                            font-family: "Roboto", sans-serif;
                            display: grid;
                            gap: 1rem;

                        }

                        .form-group {
                            display: grid;
                        }

                        .update-form button {
                            justify-self: center;
                            border: none;
                            border-radius: 10px;
                            padding: 12px;
                            background-color: rgb(0, 181, 21);
                            color: rgb(237, 237, 237);
                            font-weight: bold;
                        }

                        .update-form button:hover {
                            cursor: pointer;
                        }

                        .cancel-link-div {
                            display: flex;
                            justify-content: center;
                            margin-top: 20px;

                        }

                        .cancel-link {
                            text-decoration: none;
                            border-radius: 10px;
                            padding: 12px;
                            background-color: rgb(142, 145, 0);
                            color: rgb(255, 255, 255);
                            font-weight: bold;
                        }

                        .form-group label {
                            margin-bottom: 5px;
                        }

                        .form-group input,
                        .form-group select {
                            padding: 10px;
                            border: 1px solid rgb(182, 112, 248);
                            outline: none;
                        }
                    </style>
                    <link rel="preconnect" href="https://fonts.googleapis.com">
                    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
                    <link
                        href="https://fonts.googleapis.com/css2?family=Roboto:ital,wght@0,100..900;1,100..900&display=swap"
                        rel="stylesheet">
                </head>

                <body>
                    <form action="update" method="post" class="update-form">
                        <input type="hidden" name="id" value="<%= p.getP_id() %>">

                        <div class="form-group">

                            <label for="first_name">First Name</label>
                            <input type="text" id="first_name" name="first_name" value="<%= p.getFname() %>" required>
                        </div>

                        <div class="form-group">

                            <label for="last_name">Last Name</label>
                            <input type="text" id="last_name" name="last_name" value="<%= p.getLname() %>" required>
                        </div>

                        <div class="form-group">

                            <label for="gender">Gender</label>
                            <select id="gender" name="gender" required>
                                <option value="M">Male</option>
                                <option value="F">Female</option>
                                <option value="O">Other</option>
                            </select>
                        </div>


                        <div class="form-group">

                            <label for="date_of_birth">Date of Birth</label>
                            <input type="date" id="date_of_birth" name="date_of_birth" value="<%= p.getDob() %>"
                                required>
                        </div>

                        <div class="form-group">

                            <label for="reg_date">Registration Date</label>
                            <input type="datetime-local" name="reg_date" id="reg_date" value="<%= p.getReg_date() %>"
                                required>
                        </div>

                        <div class="form-group">

                            <label for="phone">Phone Number</label>
                            <input type="tel" id="phone" name="phone" value="<%= p.getPhone() %>" required>
                        </div>

                        <div class="form-group">

                            <label for="email">Email Address</label>
                            <input type="email" id="email" name="email" size="40" value="<%= p.getEmail() %>" required>
                        </div>


                        <div class="form-group">

                            <label for="blood_group">Blood Group</label>
                            <select id="blood_group" name="blood_group" required>

                                <option value="A+">A+</option>
                                <option value="A-">A-</option>
                                <option value="B+">B+</option>
                                <option value="B-">B-</option>
                                <option value="AB+">AB+</option>
                                <option value="AB-">AB-</option>
                                <option value="O+">O+</option>
                                <option value="O-">O-</option>
                            </select>
                        </div>

                        <div class="form-group">

                            <label for="address">Home Address</label>
                            <input type="text" id="address" name="address" size="50" value="<%= p.getAddress() %>"
                                required>
                        </div>

                        <button type="submit">Save Patient</button>
                    </form>
                    <div class="cancel-link-div">

                        <a href="Read" class="cancel-link">Cancel</a>
                    </div>
                </body>

                </html>