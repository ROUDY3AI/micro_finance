package com.studentloan.controller;


import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.studentloan.dao.UserDAO;
import com.studentloan.model.User;

//L'URL qui va déclencher ce servlet (doit correspondre à l'action du formulaire)
@WebServlet("/register")

public class RegisterServlet extends HttpServlet {
	 private static final long serialVersionUID = 1L;
	    private UserDAO userDAO = new UserDAO();
     
	  protected void doPost(HttpServletRequest request, HttpServletResponse response) 
	            throws ServletException, IOException { 
		    String nom = request.getParameter("nom");
	        String prenom = request.getParameter("prenom");
	        String email = request.getParameter("email");
	        String password = request.getParameter("password");
	        String ecole = request.getParameter("ecole");
	        String numCarte = request.getParameter("numCarte");
	        
	        // 2. Création de l'objet User
	        User newUser = new User();
	        newUser.setNom(nom);
	        newUser.setPrenom(prenom);
	        newUser.setEmail(email);
	        newUser.setPassword(password); // Note: En production, on crypterait le MDP
	        newUser.setEcole(ecole);
	        newUser.setNumCarteEtudiant(numCarte);
	        newUser.setRole("USER"); // Par défaut, tout le monde est un utilisateur étudiant
	        newUser.setSolde(0.0);   // Solde initial à zéro
	        
	        // 3. Sauvegarde dans la base de données via le DAO
	        try {
	            userDAO.saveUser(newUser);
	            // 4. Redirection vers la page de connexion avec un message de succès
	            response.sendRedirect("login.jsp?msg=success");
	        }
	         catch(Exception e)
	        {
	        	 e.printStackTrace();
	             response.sendRedirect("register.jsp?msg=error");
	        }

	  }

}
