package com.station.service;

import com.station.entity.Citerne;
import com.station.repository.CiterneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CiterneService {
    
    @Autowired
    private CiterneRepository citerneRepository;
    
    public List<Citerne> listerToutes() {
        return citerneRepository.findAll();
    }
    
    public Citerne findById(Integer id) {
        return citerneRepository.findById(id).orElse(null);
    }
    
    public Citerne save(Citerne citerne) {
        return citerneRepository.save(citerne);
    }
    
    public Citerne update(Citerne citerne) {
        return citerneRepository.save(citerne);
    }
    
    public void delete(Integer id) {
        citerneRepository.deleteById(id);
    }
    
    public Citerne findByCode(String code) {
        return citerneRepository.findByCode(code);
    }
}
