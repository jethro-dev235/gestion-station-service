package com.station.entity;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "carburant")
public class Carburant {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false, unique = true, length = 50)
    private String nom;
    
    @Column(nullable = false, precision = 10, scale = 3)
    private BigDecimal prixLitre;
    
    @Column(nullable = false)
    private String type;
    
    public Carburant() {}
    
    public Carburant(String nom, BigDecimal prixLitre, String type) {
        this.nom = nom;
        this.prixLitre = prixLitre;
        this.type = type;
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
    
    public BigDecimal getPrixLitre() {
        return prixLitre;
    }
    
    public void setPrixLitre(BigDecimal prixLitre) {
        this.prixLitre = prixLitre;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    @Override
    public String toString() {
        return "Carburant{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prixLitre=" + prixLitre +
                ", type='" + type + '\'' +
                '}';
    }
}
