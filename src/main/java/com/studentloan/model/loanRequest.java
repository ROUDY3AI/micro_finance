package com.studentloan.model;

import javax.persistence.*;
import java.util.Date;
import javax.persistence.ManyToOne;
import javax.persistence.JoinColumn;


@Entity
@Table(name = "loan_requests")


public class loanRequest {
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private String titre;
	    private String description;
	    private double montant;
	    private double montantCollecte; // Ce qui a déjà été prêté
	    
	    @Temporal(TemporalType.DATE)
	    private Date dateCreation;

	    private String statut; // "OUVERTE", "FINANCEE", "REMBOURSEE"

	    // Relation avec l'emprunteur (celui qui a créé la demande)
	    @ManyToOne
	    @JoinColumn(name = "emprunteur_id")
	    private User emprunteur;
	    
	    @ManyToOne  // <--- CETTE LIGNE EST INDISPENSABLE
	    @JoinColumn(name = "preteur_id")
	    private User preteur; // Celui qui a financé le prêt
	    
	    public loanRequest() {
	        this.dateCreation = new Date();
	        this.montantCollecte = 0.0;
	        this.statut = "OUVERTE";
	    }
	    
	    // Getters et Setters
	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }
	    public String getTitre() { return titre; }
	    public void setTitre(String titre) { this.titre = titre; }
	    public String getDescription() { return description; }
	    public void setDescription(String description) { this.description = description; }
	    public double getMontant() { return montant; }
	    public void setMontant(double montant) { this.montant = montant; }
	    public double getMontantCollecte() { return montantCollecte; }
	    public void setMontantCollecte(double montantCollecte) { this.montantCollecte = montantCollecte; }
	    public Date getDateCreation() { return dateCreation; }
	    public void setDateCreation(Date dateCreation) { this.dateCreation = dateCreation; }
	    public String getStatut() { return statut; }
	    public void setStatut(String statut) { this.statut = statut; }
	    public User getEmprunteur() { return emprunteur; }
	    public void setEmprunteur(User emprunteur) { this.emprunteur = emprunteur; }
	    
	    public User getPreteur() { return preteur; }
	    public void setPreteur(User preteur) { this.preteur = preteur; }


}

