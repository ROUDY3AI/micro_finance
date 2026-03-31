package com.studentloan.controller;


import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.studentloan.dao.LoanDao;
import com.studentloan.dao.UserDAO;
import com.studentloan.model.User;
import com.studentloan.model.loanRequest;
import com.studentloan.model.JPAUtil;
import javax.persistence.EntityManager;

@WebServlet("/repay")
public class RepayServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User emprunteur = (User) session.getAttribute("user");

        if (emprunteur == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Long loanId = Long.parseLong(request.getParameter("id"));
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        loanRequest loan = em.find(loanRequest.class, loanId);

        if (loan != null && "FINANCEE".equals(loan.getStatut())) {
            // Vérifier si l'emprunteur a assez d'argent pour rembourser
            if (emprunteur.getSolde() >= loan.getMontant()) {
                
                User preteur = loan.getPreteur();

                // 1. Débiter l'emprunteur
                emprunteur.setSolde(emprunteur.getSolde() - loan.getMontant());
                
                // 2. Créditer le prêteur
                preteur.setSolde(preteur.getSolde() + loan.getMontant());
                
                // 3. Changer le statut
                loan.setStatut("REMBOURSEE");

                // 4. Sauvegarder
                userDAO.updateUser(emprunteur);
                userDAO.updateUser(preteur);
                
                em.getTransaction().begin();
                em.merge(loan);
                em.getTransaction().commit();

                // Mettre à jour la session
                session.setAttribute("user", emprunteur);
                response.sendRedirect("home?msg=repay_success");
            } else {
                response.sendRedirect("home?error=no_money_to_repay");
            }
        }
        em.close();
    }
}