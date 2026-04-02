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
import com.studentloan.dao.UserDAO;
import com.studentloan.model.User;
import com.studentloan.model.loanRequest;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    private LoanDao loanDAO = new LoanDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User admin = (User) session.getAttribute("user");

        // SÉCURITÉ : On vérifie si c'est bien un admin
        if (admin == null || !"ADMIN".equals(admin.getRole())) {
            response.sendRedirect("login.jsp?error=unauthorized");
            return;
        }

        // 1. Récupérer toutes les données de la plateforme
        List<User> allUsers = userDAO.findAllUsers();
        List<loanRequest> allLoans = loanDAO.findAllRequests();

        // 2. Calculer quelques statistiques simples
        double totalVolume = allLoans.stream().mapToDouble(loanRequest::getMontant).sum();
        long activeLoans = allLoans.stream().filter(l -> "FINANCEE".equals(l.getStatut())).count();

        // 3. Envoyer à la JSP
        request.setAttribute("allUsers", allUsers);
        request.setAttribute("allLoans", allLoans);
        request.setAttribute("totalVolume", totalVolume);
        request.setAttribute("activeLoans", activeLoans);

        request.getRequestDispatcher("admin.jsp").forward(request, response);
    }
}