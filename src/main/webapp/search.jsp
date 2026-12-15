<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ page import="java.util.List" %>
        <%@ page import="model.Patient" %>
            <% List<Patient> ls=(List<Patient>)request.getAttribute("searchlist");
                    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
                    response.setHeader("Pragma", "no-cache");
                    response.setDateHeader("Expires", 0);

                    %>
                    <!DOCTYPE html>
                    <html>

                    <head>
                        <meta charset="UTF-8">
                        <title>Patients</title>
                        <style>
                            body {
                                font-family: "Roboto", sans-serif;
                            }

                            table,
                            th,
                            td {
                                border: 5px solid white;
                                border-collapse: collapse;

                            }

                            th,
                            td {
                                background-color: #96D4D4;
                                padding: 12px;
                                text-align: center;
                            }

                            .center {
                                margin-left: auto;
                                margin-right: auto;
                                margin-top: 20px;
                            }

                            input,
                            select,
                            textarea,
                            form button {
                                display: block;
                                margin-bottom: 10px;
                                margin-top: 5px
                            }

                            /* #open {
                                margin-left: 720px;
                                margin-top: 40px
                            } */

                            .searchform {
                                display: flex;
                                column-gap: 5px;
                                justify-content: center;
                                margin-right: 700px;
                                margin-left: 120px;
                            }

                            a {
                                text-decoration: none;
                            }

                            .header {
                                display: flex;
                                margin-top: 20px;
                            }

                            #open {
                                margin-right: 50px;
                                border: none;
                                border-radius: 10px;
                                padding: 12px;
                                background-color: rgb(0, 181, 21);
                                color: rgb(237, 237, 237);
                                font-weight: bold;
                            }

                            #open:hover {
                                cursor: pointer;
                            }

                            .sortlink {
                                align-self: center;
                                border-radius: 10px;
                                padding: 12px;
                                background-color: bisque;
                                color: black;
                                font-weight: bold;
                            }

                            .editlink,
                            .deletelink {
                                padding: 8px;
                                border-radius: 12px;
                                background-color: rgb(28, 63, 220);
                                color: white;
                                font-weight: bold;

                            }

                            .deletelink {
                                margin-left: 5px;
                                background-color: rgb(255, 60, 60);
                            }
                        </style>
                        <link rel="preconnect" href="https://fonts.googleapis.com">
                        <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
                        <link
                            href="https://fonts.googleapis.com/css2?family=Roboto:ital,wght@0,100..900;1,100..900&display=swap"
                            rel="stylesheet">
                    </head>

                    <body>
                        <div class="header">
                            <form action="Search" method="post" class="searchform">
                                <input type="text" name="search" id="search" placeholder="First or Last name">
                                <button type="submit">Search</button>
                            </form>
                            <button id="open">Add patient</button>
                            <a href="Sort" class="sortlink">Sort by recently registered</a>
                        </div>
                        <table class="center">
                            <caption>Patient Data</caption>
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>First Name</th>
                                    <th>Last Name</th>
                                    <th>Gender</th>
                                    <th>DOB</th>
                                    <th>Phone</th>
                                    <th>Email</th>
                                    <th>Address</th>
                                    <th>Blood Group</th>
                                    <th>Registration Date</th>
                                    <th>Modify</th>

                                </tr>

                            </thead>
                            <tbody>
                                <% for(Patient p:ls) { %>
                                    <tr>
                                        <td>
                                            <%=p.getP_id()%>
                                        </td>
                                        <td>
                                            <%=p.getFname()%>
                                        </td>
                                        <td>
                                            <%=p.getLname()%>
                                        </td>
                                        <td>
                                            <%=p.getGender()%>
                                        </td>
                                        <td>
                                            <%=p.getDob()%>
                                        </td>
                                        <td>
                                            <%=p.getPhone()%>
                                        </td>
                                        <td>
                                            <%=p.getEmail()%>
                                        </td>
                                        <td>
                                            <%=p.getAddress()%>
                                        </td>
                                        <td>
                                            <%=p.getBlood_group()%>
                                        </td>
                                        <td>
                                            <%=p.getReg_date_formatted()%>
                                        </td>
                                        <td>
                                            <a href="update?id=<%= p.getP_id() %>" class="editlink">Edit</a>
                                            <a href="delete?id=<%= p.getP_id() %>" onclick="return confirmDelete()"
                                                class="deletelink">Delete</a>
                                        </td>
                                    </tr>
                                    <% }%>
                            </tbody>
                        </table>

                        <dialog id="dialog">
                            <form action="Add" method="POST">

                                <label for="first_name">First Name</label>
                                <input type="text" id="first_name" name="first_name" required>

                                <label for="last_name">Last Name</label>
                                <input type="text" id="last_name" name="last_name" required>

                                <label for="gender">Gender</label>
                                <select id="gender" name="gender" required>
                                    <option value="Male">Male</option>
                                    <option value="Female">Female</option>
                                    <option value="Other">Other</option>
                                </select>
                                </div>

                                <label for="date_of_birth">Date of Birth</label>
                                <input type="date" id="date_of_birth" name="date_of_birth" required>

                                <label for="reg_date">Registration Date</label>
                                <input type="datetime-local" name="reg_date" id="reg_date">

                                <label for="phone">Phone Number</label>
                                <input type="tel" id="phone" name="phone" required>

                                <label for="email">Email Address</label>
                                <input type="email" id="email" name="email" size="40" required>
                                </div>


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

                                <label for="address">Home Address</label>
                                <textarea id="address" name="address" rows="4" cols="30" required></textarea>

                                <button type="submit">Save Patient</button>
                                </div>
                            </form>

                            <button type="button" id="close">Cancel</button>

                        </dialog>



                        <script>
                            const dialog = document.getElementById("dialog");
                            const openButton = document.getElementById("open");
                            const closeButton = document.getElementById("close");


                            if (openButton) {
                                openButton.addEventListener("click", () => {
                                    dialog.showModal();
                                });
                            }

                            if (closeButton) {
                                closeButton.addEventListener("click", () => {
                                    dialog.close();
                                });
                            }

                            function confirmDelete() {
                                return confirm("Are you sure you want to delete this patient?");
                            }
                        </script>
                    </body>

                    </html>