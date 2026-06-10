package com.station.service;

import com.station.entity.Pompe;
import com.station.repository.PompeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PompeService {
    
    @Autowired
    private PompeRepository pompeRepository;
    
    public List<Pompe> listerToutes() {
        return pompeRepository.findAll();
    }
    
    public Pompe findById(Integer id) {
        return pompeRepository.findById(id).orElse(null);
    }
    
    public Pompe save(Pompe pompe) {
        return pompeRepository.save(pompe);
    }
    
    public Pompe update(Pompe pompe) {
        return pompeRepository.save(pompe);
    }
    
    public void delete(Integer id) {
        pompeRepository.deleteById(id);
    }
    
    public Pompe findByNumero(String numero) {
        return pompeRepository.findByNumero(numero);
    }
}
