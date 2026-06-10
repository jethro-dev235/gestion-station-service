package com.station.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "vente")
public class Vente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false, precision = 10, scale = 3)
    private BigDecimal quantite;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal montantTotal;
    
    @Column(nullable = false)
    private LocalDateTime dateVente;
    
    @ManyToOne
    @JoinColumn(name = "carburant_id", nullable = false)
    private Carburant carburant;
    
    @ManyToOne
    @JoinColumn(name = "pompe_id", nullable = false)
    private Pompe pompe;
    
    @ManyToOne
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employe;
    
    public Vente() {}
    
    public Vente(BigDecimal quantite, BigDecimal montantTotal, LocalDateTime dateVente, 
                 Carburant carburant, Pompe pompe, Employe employe) {
        this.quantite = quantite;
        this.montantTotal = montantTotal;
        this.dateVente = dateVente;
        this.carburant = carburant;
        this.pompe = pompe;
        this.employe = employe;
    }
    
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public BigDecimal getQuantite() {
        return quantite;
    }
    
    public void setQuantite(BigDecimal quantite) {
        this.quantite = quantite;
    }
    
    public BigDecimal getMontantTotal() {
        return montantTotal;
    }
    
    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }
    
    public LocalDateTime getDateVente() {
        return dateVente;
    }
    
    public void setDateVente(LocalDateTime dateVente) {
        this.dateVente = dateVente;
    }
    
    public Carburant getCarburant() {
        return carburant;
    }
    
    public void setCarburant(Carburant carburant) {
        this.carburant = carburant;
    }
    
    public Pompe getPompe() {
        return pompe;
    }
    
    public void setPompe(Pompe pompe) {
        this.pompe = pompe;
    }
    
    public Employe getEmploye() {
        return employe;
    }
    
    public void setEmploye(Employe employe) {
        this.employe = employe;
    }
    
    @Override
    public String toString() {
        return "Vente{" +
                "id=" + id +
                ", quantite=" + quantite +
                ", montantTotal=" + montantTotal +
                ", dateVente=" + dateVente +
                ", carburant=" + (carburant != null ? carburant.getNom() : "null") +
                ", pompe=" + (pompe != null ? pompe.getNumero() : "null") +
                ", employe=" + (employe != null ? employe.getNom() + " " + employe.getPrenom() : "null") +
                '}';
    }
}
