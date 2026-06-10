package com.station.controller;

import com.station.entity.Employe;
import com.station.service.EmployeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employes")
public class EmployeController {
    
    @Autowired
    private EmployeService employeService;
    
    @GetMapping
    public String listEmployes(Model model) {
        model.addAttribute("employes", employeService.listerTous());
        return "employes/list";
    }
    
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employe", new Employe());
        return "employes/form";
    }
    
    @PostMapping("/save")
    public String saveEmploye(@ModelAttribute Employe employe) {
        employeService.save(employe);
        return "redirect:/employes";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Employe employe = employeService.findById(id);
        model.addAttribute("employe", employe);
        return "employes/form";
    }
    
    @PostMapping("/update/{id}")
    public String updateEmploye(@PathVariable Integer id, @ModelAttribute Employe employe) {
        employe.setId(id);
        employeService.update(employe);
        return "redirect:/employes";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteEmploye(@PathVariable Integer id) {
        employeService.delete(id);
        return "redirect:/employes";
    }
}
