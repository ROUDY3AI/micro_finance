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
         
         // 1. On valide l'utilisateur via le DAO
         User user = userDAO.validateUser(email, password);
         
         if (user != null) {
             // 2. CONNEXION RÉUSSIE : On crée la session
             HttpSession session = request.getSession();
             session.setAttribute("user", user); 
             
             // --- 3. REDIRECTION AUTOMATISÉE SELON LE RÔLE ---
             // On vérifie si le rôle dans la base de données est "ADMIN"
             if ("ADMIN".equals(user.getRole())) {
                 // Si c'est un admin, on l'envoie sur le panneau d'administration
                 response.sendRedirect("admin");
             } else {
                 // Sinon (étudiant normal), on l'envoie sur le dashboard classique
                 response.sendRedirect("home");
             }
         } else {
             // 4. ÉCHEC DE CONNEXION
             response.sendRedirect("login.jsp?error=invalid");
         }
    }
}