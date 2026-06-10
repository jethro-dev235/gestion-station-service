package com.station.service;

import com.station.entity.Employe;
import com.station.repository.EmployeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeService {
    
    @Autowired
    private EmployeRepository employeRepository;
    
    public List<Employe> listerTous() {
        return employeRepository.findAll();
    }
    
    public Employe findById(Integer id) {
        return employeRepository.findById(id).orElse(null);
    }
    
    public Employe save(Employe employe) {
        return employeRepository.save(employe);
    }
    
    public Employe update(Employe employe) {
        return employeRepository.save(employe);
    }
    
    public void delete(Integer id) {
        employeRepository.deleteById(id);
    }
    
    public Employe findByMatricule(String matricule) {
        return employeRepository.findByMatricule(matricule);
    }
}
