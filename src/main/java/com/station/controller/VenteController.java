package com.station.controller;

import com.station.entity.Vente;
import com.station.service.VenteService;
import com.station.service.PompeService;
import com.station.service.EmployeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ventes")
public class VenteController {
    
    @Autowired
    private VenteService venteService;
    
    @Autowired
    private PompeService pompeService;
    
    @Autowired
    private EmployeService employeService;
    
    @GetMapping
    public String listVentes(Model model) {
        model.addAttribute("ventes", venteService.listerToutes());
        return "ventes/list";
    }
    
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("vente", new Vente());
        model.addAttribute("pompes", pompeService.listerToutes());
        model.addAttribute("employes", employeService.listerTous());
        return "ventes/form";
    }
    
    @PostMapping("/save")
    public String saveVente(@ModelAttribute Vente vente) {
        venteService.save(vente);
        return "redirect:/ventes";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteVente(@PathVariable Integer id) {
        venteService.delete(id);
        return "redirect:/ventes";
    }
}
