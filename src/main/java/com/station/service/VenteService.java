package com.station.service;

import com.station.entity.Vente;
import com.station.repository.VenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VenteService {
    
    @Autowired
    private VenteRepository venteRepository;
    
    public List<Vente> listerToutes() {
        return venteRepository.findAll();
    }
    
    public Vente findById(Integer id) {
        return venteRepository.findById(id).orElse(null);
    }
    
    public Vente save(Vente vente) {
        return venteRepository.save(vente);
    }
    
    public Vente update(Vente vente) {
        return venteRepository.save(vente);
    }
    
    public void delete(Integer id) {
        venteRepository.deleteById(id);
    }
}
