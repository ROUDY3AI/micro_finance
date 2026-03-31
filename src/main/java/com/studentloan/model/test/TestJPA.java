package com.studentloan.model.test;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import com.studentloan.model.JPAUtil;
import com.studentloan.model.User;

public class TestJPA {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 // 1. On récupère la fabrique d'EntityManager depuis notre JPAUtil
        EntityManagerFactory factory = JPAUtil.getEntityManagerFactory();
        
        // 2. On crée un EntityManager (notre gestionnaire de base de données)
        EntityManager em = factory.createEntityManager();
        
        // 3. On démarre une transaction (indispensable pour les écritures)
        EntityTransaction tx = em.getTransaction();
        
        try {
            tx.begin();
            
            // 4. On crée un utilisateur de test
            User testUser = new User();
            testUser.setNom("Dupont");
            testUser.setPrenom("Jean");
            testUser.setEmail("jean.dupont@ecole.fr");
            testUser.setPassword("1234");
            testUser.setNumCarteEtudiant("ETU2024-001");
            testUser.setEcole("Université slimane Mulay");
            testUser.setRole("USER");
            testUser.setSolde(100.0);
            
            // 5. On demande à JPA d'enregistrer l'utilisateur
            em.persist(testUser);
            
            // 6. On valide la transaction
            tx.commit();
            
            System.out.println("Test réussi ! L'utilisateur a été enregistré.");
	}
      catch(Exception e){
    	  if (tx.isActive()) tx.rollback(); // En cas d'erreur, on annule tout
          e.printStackTrace();
          System.out.println(" Erreur lors du test : " + e.getMessage());
    }	
        finally {
            // 7. On ferme l'EntityManager
            em.close();
            JPAUtil.shutdown();
        }
   
      }
      

}
