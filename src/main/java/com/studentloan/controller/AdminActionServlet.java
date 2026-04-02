package com.studentloan.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.studentloan.dao.LoanDao;

@WebServlet("/adminAction")
public class AdminActionServlet extends HttpServlet {
    private LoanDao loanDAO = new LoanDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String action = request.getParameter("action");
       
        String idStr = request.getParameter("id");
        
        if (action != null && idStr != null) {
            Long id = Long.parseLong(idStr);
            if ("deleteLoan".equals(action)) {
                loanDAO.deleteLoan(id);
            }
        }    
        
        response.sendRedirect("admin?msg=action_success");
    }
}
