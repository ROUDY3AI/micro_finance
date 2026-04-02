package com.studentloan.model;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "users")

public class User implements Serializable {
	private static final long serialVersionUID = 1L;
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String nom;
	    private String prenom;
	    
	    @Column(unique = true, nullable = false)
	    private String email;
	    
	    private String password;
	    
	    @Column(name = "num_carte_etudiant")
	    private String numCarteEtudiant;
	    
	    private String ecole;
	    
	    private String role; // "ADMIN" ou "USER"
	    
	    private double solde; // Argent disponible sur la plateforme
	    
	    // Constructeurs
	    public User() {}
	    
	 // Getters et Setters (Indispensable pour JPA)
	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }
	    public String getNom() { return nom; }
	    public void setNom(String nom) { this.nom = nom; }
	    public String getPrenom() { return prenom; }
	    public void setPrenom(String prenom) { this.prenom = prenom; }
	    public String getEmail() { return email; }
	    public void setEmail(String email) { this.email = email; }
	    public String getPassword() { return password; }
	    public void setPassword(String password) { this.password = password; }
	    public String getNumCarteEtudiant() { return numCarteEtudiant; }
	    public void setNumCarteEtudiant(String numCarteEtudiant) { this.numCarteEtudiant = numCarteEtudiant; }

	    public String getEcole() { return ecole; }
	    public void setEcole(String ecole) { this.ecole = ecole; }
	    public String getRole() { return role; }
	    public void setRole(String role) { this.role = role; }
	    public double getSolde() { return solde; }
	    public void setSolde(double solde) { this.solde = solde; }
}
