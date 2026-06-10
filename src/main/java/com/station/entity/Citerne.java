package com.station.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Entity
@Table(name = "citerne")
public class Citerne {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false, unique = true)
    private String code;
    
    @Column(nullable = false, precision = 10, scale = 3)
    private BigDecimal capaciteMax;
    
    @Column(nullable = false, precision = 10, scale = 3)
    private BigDecimal quantiteActuelle;
    
    @ManyToOne
    @JoinColumn(name = "carburant_id", nullable = false)
    private Carburant carburant;
    
    public Citerne() {}
    
    public Citerne(String code, BigDecimal capaciteMax, BigDecimal quantiteActuelle, Carburant carburant) {
        this.code = code;
        this.capaciteMax = capaciteMax;
        this.quantiteActuelle = quantiteActuelle;
        this.carburant = carburant;
    }
    
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public BigDecimal getCapaciteMax() {
        return capaciteMax;
    }
    
    public void setCapaciteMax(BigDecimal capaciteMax) {
        this.capaciteMax = capaciteMax;
    }
    
    public BigDecimal getQuantiteActuelle() {
        return quantiteActuelle;
    }
    
    public void setQuantiteActuelle(BigDecimal quantiteActuelle) {
        this.quantiteActuelle = quantiteActuelle;
    }
    
    public Carburant getCarburant() {
        return carburant;
    }
    
    public void setCarburant(Carburant carburant) {
        this.carburant = carburant;
    }
    
    public BigDecimal getNiveauRemplissage() {
        if (capaciteMax.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return quantiteActuelle.divide(capaciteMax, 3, RoundingMode.HALF_UP)
                .multiply(new BigDecimal("100"));
    }
    
    @Override
    public String toString() {
        return "Citerne{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", capaciteMax=" + capaciteMax +
                ", quantiteActuelle=" + quantiteActuelle +
                ", carburant=" + (carburant != null ? carburant.getNom() : "null") +
                '}';
    }
}
