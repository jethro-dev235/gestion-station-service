package com.station.entity;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "employe")
public class Employe {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false, length = 50)
    private String nom;
    
    @Column(nullable = false, length = 50)
    private String prenom;
    
    @Column(nullable = false, unique = true, length = 20)
    private String matricule;
    
    @Column(nullable = false)
    private String poste;
    
    @Column(nullable = false)
    private LocalDate dateEmbauche;
    
    @Column(nullable = false)
    private String telephone;
    
    public Employe() {}
    
    public Employe(String nom, String prenom, String matricule, String poste, 
                   LocalDate dateEmbauche, String telephone) {
        this.nom = nom;
        this.prenom = prenom;
        this.matricule = matricule;
        this.poste = poste;
        this.dateEmbauche = dateEmbauche;
        this.telephone = telephone;
    }
    
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public String getMatricule() {
        return matricule;
    }
    
    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }
    
    public String getPoste() {
        return poste;
    }
    
    public void setPoste(String poste) {
        this.poste = poste;
    }
    
    public LocalDate getDateEmbauche() {
        return dateEmbauche;
    }
    
    public void setDateEmbauche(LocalDate dateEmbauche) {
        this.dateEmbauche = dateEmbauche;
    }
    
    public String getTelephone() {
        return telephone;
    }
    
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    
    @Override
    public String toString() {
        return "Employe{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", matricule='" + matricule + '\'' +
                ", poste='" + poste + '\'' +
                ", dateEmbauche=" + dateEmbauche +
                ", telephone='" + telephone + '\'' +
                '}';
    }
}
