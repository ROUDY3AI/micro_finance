package com.studentloan.controller;


import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.studentloan.dao.LoanDao;
import com.studentloan.model.loanRequest;
import com.studentloan.model.User;

@WebServlet("/createLoan")
public class loanRequestServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private LoanDao loanDao = new LoanDao();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Vérifier si l'utilisateur est bien connecté
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("user");

        if (currentUser == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // 2. Récupérer les données du formulaire
        String titre = request.getParameter("titre");
        double montant = Double.parseDouble(request.getParameter("montant"));
        String description = request.getParameter("description");

        // 3. Créer l'objet LoanRequest
        loanRequest loan = new loanRequest();
        loan.setTitre(titre);
        loan.setMontant(montant);
        loan.setDescription(description);
        loan.setEmprunteur(currentUser); // On lie la demande à l'utilisateur en session
        loan.setStatut("OUVERTE"); 

        // 4. Sauvegarder en base de données
        loanDao.saveLoanRequest(loan);

        // 5. Redirection vers le dashboard
        response.sendRedirect("home");
    }
}