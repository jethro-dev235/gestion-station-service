package com.station.controller;

import com.station.entity.Carburant;
import com.station.service.CarburantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/carburants")
public class CarburantController {
    
    @Autowired
    private CarburantService carburantService;
    
    @GetMapping
    public String listCarburants(Model model) {
        model.addAttribute("carburants", carburantService.listerTous());
        return "carburants/list";
    }
    
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("carburant", new Carburant());
        return "carburants/form";
    }
    
    @PostMapping("/save")
    public String saveCarburant(@ModelAttribute Carburant carburant) {
        carburantService.save(carburant);
        return "redirect:/carburants";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Carburant carburant = carburantService.findById(id);
        model.addAttribute("carburant", carburant);
        return "carburants/form";
    }
    
    @PostMapping("/update/{id}")
    public String updateCarburant(@PathVariable Integer id, @ModelAttribute Carburant carburant) {
        carburant.setId(id);
        carburantService.update(carburant);
        return "redirect:/carburants";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteCarburant(@PathVariable Integer id) {
        carburantService.delete(id);
        return "redirect:/carburants";
    }
}
