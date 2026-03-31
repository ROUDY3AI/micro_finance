package com.studentloan.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.studentloan.dao.LoanDao;
import com.studentloan.dao.UserDAO; // On importe le DAO utilisateur
import com.studentloan.model.loanRequest;
import com.studentloan.model.User;

@WebServlet("/home")
public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private LoanDao loanDAO = new LoanDao();
    private UserDAO userDAO = new UserDAO(); // On instancie le DAO utilisateur

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User sessionUser = (User) session.getAttribute("user");

        // Sécurité : si l'utilisateur n'est pas en session, retour au login
        if (sessionUser == null) {
            response.sendRedirect("dashboard.jsp");
            return;
        }

        // --- C'EST ICI QUE LE SOLDE SE RAFRAICHIT ---
        // On va chercher la version "réelle" de l'utilisateur dans MySQL
        User freshUser = userDAO.findById(sessionUser.getId());
        
        // On remet l'utilisateur à jour dans la session pour que dashboard.jsp voie le nouveau solde
        session.setAttribute("user", freshUser);

        // On récupère ses demandes de prêt
        List<loanRequest> myLoans = loanDAO.findUserRequests(freshUser.getId());
        request.setAttribute("myLoans", myLoans);
        
        // On affiche enfin le dashboard
        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
    }
}