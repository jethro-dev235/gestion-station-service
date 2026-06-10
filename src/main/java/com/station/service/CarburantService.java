package com.station.service;

import com.station.entity.Carburant;
import com.station.repository.CarburantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarburantService {
    
    @Autowired
    private CarburantRepository carburantRepository;
    
    public List<Carburant> listerTous() {
        return carburantRepository.findAll();
    }
    
    public Carburant findById(Integer id) {
        return carburantRepository.findById(id).orElse(null);
    }
    
    public Carburant save(Carburant carburant) {
        return carburantRepository.save(carburant);
    }
    
    public Carburant update(Carburant carburant) {
        return carburantRepository.save(carburant);
    }
    
    public void delete(Integer id) {
        carburantRepository.deleteById(id);
    }
    
    public Carburant findByNom(String nom) {
        return carburantRepository.findByNom(nom);
    }
}
