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

@WebServlet("/lend")
public class LendServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private LoanDao loanDAO = new LoanDao();
    private UserDAO userDAO = new UserDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User preteur = (User) session.getAttribute("user");

        if (preteur == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // 1. Récupérer l'ID de la demande de prêt
        Long loanId = Long.parseLong(request.getParameter("id"));
        
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        loanRequest loan = em.find(loanRequest.class, loanId);

        // 2. Vérifications de sécurité
        if (loan != null && "OUVERTE".equals(loan.getStatut())) {
            
            // On ne peut pas se prêter à soi-même
            if (loan.getEmprunteur().getId().equals(preteur.getId())) {
                response.sendRedirect("browse?error=self_lend");
                return;
            }

            // Vérifier si le prêteur a assez d'argent
            if (preteur.getSolde() >= loan.getMontant()) {
                
                // --- LA TRANSACTION ---
                // a. Débiter le prêteur
                preteur.setSolde(preteur.getSolde() - loan.getMontant());
                
                // b. Créditer l'emprunteur (virtuellement sur son solde)
                User emprunteur = loan.getEmprunteur();
                emprunteur.setSolde(emprunteur.getSolde() + loan.getMontant());
                
                // c. Marquer la demande comme financée
                loan.setStatut("FINANCEE");

                // d. Sauvegarder tout en base de données
                userDAO.updateUser(preteur);
                userDAO.updateUser(emprunteur);
                
                // Pour mettre à jour le prêt, on utilise le merge du DAO
                
                em.getTransaction().begin();

             // On enregistre le lien preteur <-> pret
             loan.setPreteur(preteur); 
             loan.setStatut("FINANCEE");

             // On met à jour les objets
             em.merge(loan);
             em.merge(preteur);
             em.merge(emprunteur);

             em.getTransaction().commit();

                response.sendRedirect("home?status=loan_success");
            } else {
                // Pas assez d'argent
                response.sendRedirect("home?error=insufficient_funds");
            }
        }
        em.close();
    }
}