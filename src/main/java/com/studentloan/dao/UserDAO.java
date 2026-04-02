package com.studentloan.dao;

import com.studentloan.model.User;
import com.studentloan.model.JPAUtil;

import java.awt.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;


public class UserDAO {

	 public void saveUser(User user) {
	        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
	        EntityTransaction tx = em.getTransaction();
	        try {
	            tx.begin();
	            em.persist(user);
	            tx.commit();
	        } catch (Exception e) {
	            if (tx.isActive()) tx.rollback();
	            e.printStackTrace();
	        } finally {
	            em.close();
	        }
	    }
	 
	 public User findByEmail(String email) {
	        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
	        try {
	            return em.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
	                     .setParameter("email", email)
	                     .getSingleResult();
	        } catch (Exception e) {
	            return null;
	        } finally {
	            em.close();
	        }
	    }
	 
	 public User validateUser(String email, String password) {
		    EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
		    try {
		        // On cherche l'utilisateur qui a cet email ET ce mot de passe
		        return em.createQuery("SELECT u FROM User u WHERE u.email = :email AND u.password = :pass", User.class)
		                 .setParameter("email", email)
		                 .setParameter("pass", password)
		                 .getSingleResult();
		    } catch (Exception e) {
		        return null; // Si aucun utilisateur n'est trouvé, on retourne null
		    } finally {
		        em.close();
		    }
		}
	 public void updateUser(User user) {
		    EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
		    EntityTransaction tx = em.getTransaction();
		    try {
		        tx.begin();
		        em.merge(user); // Met à jour l'utilisateur existant
		        tx.commit();
		    } catch (Exception e) {
		        if (tx.isActive()) tx.rollback();
		        e.printStackTrace();
		    } finally {
		        em.close();
		    }
		    
		    
		} // Dans UserDAO.java
	// Dans UserDAO.java, ajoute cette méthode :
	 public User findById(Long id) {
	     EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
	     try {
	         return em.find(User.class, id);
	     } finally {
	         em.close();
	     }
	 }
	 
	 public java.util.List<User> findAllUsers() {
		    javax.persistence.EntityManager em = com.studentloan.model.JPAUtil.getEntityManagerFactory().createEntityManager();
		    try {
		        // Cette requête récupère TOUS les utilisateurs de la table
		        return em.createQuery("SELECT u FROM User u", User.class).getResultList();
		    } finally {
		        em.close();
		    }
		}
	 
}

