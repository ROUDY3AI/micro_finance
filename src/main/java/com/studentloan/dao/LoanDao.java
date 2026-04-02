package com.studentloan.dao;

import com.studentloan.model.loanRequest;
import com.studentloan.model.JPAUtil;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;

public class LoanDao {

    public void saveLoanRequest(loanRequest loan) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(loan);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // Pour afficher toutes les demandes disponibles sur la plateforme
    public List<loanRequest> findAllOpenRequests() {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT l FROM loanRequest l WHERE l.statut = 'OUVERTE'", loanRequest.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<loanRequest> findUserRequests(Long userId) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT l FROM loanRequest l WHERE l.emprunteur.id = :uid", loanRequest.class)
                     .setParameter("uid", userId)
                     .getResultList();
        } finally {
            em.close();
        }
    }
    public java.util.List<com.studentloan.model.loanRequest> findAllRequests() {
        javax.persistence.EntityManager em = com.studentloan.model.JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            // Cette requête récupère TOUTES les demandes de prêt de la plateforme
            return em.createQuery("SELECT l FROM loanRequest l", com.studentloan.model.loanRequest.class).getResultList();
        } finally {
            em.close();
        }
    }
    
    public void deleteLoan(Long id) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            loanRequest loan = em.find(loanRequest.class, id);
            if (loan != null) {
                em.remove(loan);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}