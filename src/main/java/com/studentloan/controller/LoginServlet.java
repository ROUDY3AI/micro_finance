package com.studentloan.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.studentloan.dao.UserDAO;
import com.studentloan.model.User;

@WebServlet("/login")

public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private UserDAO userDAO = new UserDAO();
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException { 
    	
    	 String email = request.getParameter("email");
         String password = request.getParameter("password");
         
         // Utilisation de la méthode validateUser que nous avons ajoutée au DAO
         User user = userDAO.validateUser(email, password);
         
         if (user != null) {
             // CONNEXION RÉUSSIE
             HttpSession session = request.getSession();
             session.setAttribute("user", user); // On stocke l'utilisateur complet en session
             
             // Redirection vers le tableau de bord
            response.sendRedirect("home");
             //response.sendRedirect("dashboard");
         }    
         
         else {
        	// ÉCHEC DE CONNEXION
             response.sendRedirect("login.jsp?error=invalid");
         }
          
    }


}
