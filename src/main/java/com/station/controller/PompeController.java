package com.station.controller;

import com.station.entity.Pompe;
import com.station.service.PompeService;
import com.station.service.CarburantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pompes")
public class PompeController {
    
    @Autowired
    private PompeService pompeService;
    
    @Autowired
    private CarburantService carburantService;
    
    @GetMapping
    public String listPompes(Model model) {
        model.addAttribute("pompes", pompeService.listerToutes());
        return "pompes/list";
    }
    
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("pompe", new Pompe());
        model.addAttribute("carburants", carburantService.listerTous());
        return "pompes/form";
    }
    
    @PostMapping("/save")
    public String savePompe(@ModelAttribute Pompe pompe) {
        pompeService.save(pompe);
        return "redirect:/pompes";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Pompe pompe = pompeService.findById(id);
        model.addAttribute("pompe", pompe);
        model.addAttribute("carburants", carburantService.listerTous());
        return "pompes/form";
    }
    
    @PostMapping("/update/{id}")
    public String updatePompe(@PathVariable Integer id, @ModelAttribute Pompe pompe) {
        pompe.setId(id);
        pompeService.update(pompe);
        return "redirect:/pompes";
    }
    
    @GetMapping("/delete/{id}")
    public String deletePompe(@PathVariable Integer id) {
        pompeService.delete(id);
        return "redirect:/pompes";
    }
    
    @GetMapping("/toggle/{id}")
    public String toggleActive(@PathVariable Integer id) {
        Pompe pompe = pompeService.findById(id);
        pompe.setActive(!pompe.getActive());
        pompeService.update(pompe);
        return "redirect:/pompes";
    }
}
