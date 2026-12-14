package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Patient;
import model.PatientDAO;

import java.io.IOException;
import java.util.List;


@WebServlet("/Read")
public class Read extends HttpServlet {
	private static final long serialVersionUID = 1L;
    PatientDAO dao=new PatientDAO();
    
    public Read() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 List<Patient> ls=dao.read();
		 request.setAttribute("patientlist", ls);
		 request.getRequestDispatcher("patients.jsp").forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

}
