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
import com.studentloan.model.JPAUtil;
import javax.persistence.EntityManager;

@WebServlet("/recharge")
public class RechargeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDAO userDAO = new UserDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User sessionUser = (User) session.getAttribute("user");

        // SI REDIRECTION VERS LOGIN : C'est ici que ça bloque
        if (sessionUser == null) {
            System.out.println("DEBUG: Utilisateur non trouvé en session, redirection login.");
            response.sendRedirect("dashboard.jsp");
            return;
        }

        try {
            double amount = Double.parseDouble(request.getParameter("amount"));

            // 1. Récupérer une version "fraîche" de l'utilisateur depuis la DB
            EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
            User dbUser = em.find(User.class, sessionUser.getId());

            if (dbUser != null) {
                // 2. Mettre à jour le solde
                dbUser.setSolde(dbUser.getSolde() + amount);
                
                // 3. Sauvegarder en base de données via le DAO
                userDAO.updateUser(dbUser);

                // 4. TRÈS IMPORTANT : Mettre à jour l'objet dans la session
                session.setAttribute("user", dbUser);
                
                System.out.println("DEBUG: Recharge réussie de " + amount + " dh pour " + dbUser.getEmail());
            }
            em.close();

            // 5. Redirection vers le dashboard chargé par le Servlet /home
            response.sendRedirect("home");
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("recharge.jsp?error=invalid");
        }
    }
}