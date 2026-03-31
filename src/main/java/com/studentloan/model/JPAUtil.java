package com.studentloan.model;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;


public class JPAUtil {

	private static final EntityManagerFactory factory;
	static {
        // Le nom "StudentLoanPU" doit correspondre à celui dans persistence.xml
        factory = Persistence.createEntityManagerFactory("StudentLoanPU");
    }
	
	 public static EntityManagerFactory getEntityManagerFactory() {
	        return factory;
	    }
	 
	 public static void shutdown() {
		 
	        if (factory != null) {
	            factory.close();
	        }
	    }
}
