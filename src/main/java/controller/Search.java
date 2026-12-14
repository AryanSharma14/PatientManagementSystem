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


@WebServlet("/Search")
public class Search extends HttpServlet {
	private static final long serialVersionUID = 1L;
    PatientDAO dao=new PatientDAO();  
    
    public Search() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String s=request.getParameter("search");
		List<Patient> ls=dao.search(s);
		request.setAttribute("searchlist", ls);
		request.getRequestDispatcher("search.jsp").forward(request, response);
	}

}
