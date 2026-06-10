package com.station.entity;

import javax.persistence.*;

@Entity
@Table(name = "pompe")
public class Pompe {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false, unique = true)
    private String numero;
    
    @Column(nullable = false)
    private Boolean active;
    
    @ManyToOne
    @JoinColumn(name = "carburant_id", nullable = false)
    private Carburant carburant;
    
    public Pompe() {}
    
    public Pompe(String numero, Boolean active, Carburant carburant) {
        this.numero = numero;
        this.active = active;
        this.carburant = carburant;
    }
    
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getNumero() {
        return numero;
    }
    
    public void setNumero(String numero) {
        this.numero = numero;
    }
    
    public Boolean getActive() {
        return active;
    }
    
    public void setActive(Boolean active) {
        this.active = active;
    }
    
    public Carburant getCarburant() {
        return carburant;
    }
    
    public void setCarburant(Carburant carburant) {
        this.carburant = carburant;
    }
    
    @Override
    public String toString() {
        return "Pompe{" +
                "id=" + id +
                ", numero='" + numero + '\'' +
                ", active=" + active +
                ", carburant=" + (carburant != null ? carburant.getNom() : "null") +
                '}';
    }
}
