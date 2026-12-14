package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Patient;
import model.PatientDAO;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;


@WebServlet("/update")
public class Update extends HttpServlet {
	private static final long serialVersionUID = 1L;
	PatientDAO dao=new PatientDAO();
       
  
    public Update() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Integer id=Integer.parseInt(request.getParameter("id"));
		
		Patient p=dao.readPatient(id);
		request.setAttribute("patientdetails", p);
		request.getRequestDispatcher("update.jsp").forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Integer id=Integer.parseInt(request.getParameter("id"));
		String fname=request.getParameter("first_name");
		String lname=request.getParameter("last_name");
		String gender=request.getParameter("gender");
		String dob_str=request.getParameter("date_of_birth");
		LocalDate dob=LocalDate.parse(dob_str);
		String phone=request.getParameter("phone");
		String email=request.getParameter("email");
		String blood_group=request.getParameter("blood_group");
		String address=request.getParameter("address");
		String reg_date_str=request.getParameter("reg_date");
		LocalDateTime reg_date=LocalDateTime.parse(reg_date_str);
		
		Patient p = new Patient(id, fname, lname, gender, dob, phone, email, address, blood_group, reg_date);
		
		int i=dao.update(p);
		
		if(i!=0) {
			response.sendRedirect("Read");
		}
		else {
			System.out.println("failed");
		}
	}

}
