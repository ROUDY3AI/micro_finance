package com.studentloan.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.studentloan.dao.LoanDao;
import com.studentloan.model.loanRequest;


	@WebServlet("/browse")
	public class BrowseLoansServlet extends HttpServlet {
	    private static final long serialVersionUID = 1L;
	    private LoanDao loanDAO = new LoanDao();

	    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	            throws ServletException, IOException {
	    	  // 1. Récupérer toutes les demandes "OUVERTES" via le DAO
	        List<loanRequest> allLoans = loanDAO.findAllOpenRequests();
	        
	        // 2. Transmettre la liste à la page JSP
	        request.setAttribute("loansList", allLoans);
	        
	        // 3. Rediriger vers la page d'affichage
	        request.getRequestDispatcher("browseloans.jsp").forward(request, response);
	    } 
	    
}
