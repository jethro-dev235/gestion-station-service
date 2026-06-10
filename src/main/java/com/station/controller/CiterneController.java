package com.station.controller;

import com.station.entity.Citerne;
import com.station.service.CiterneService;
import com.station.service.CarburantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/citernes")
public class CiterneController {
    
    @Autowired
    private CiterneService citerneService;
    
    @Autowired
    private CarburantService carburantService;
    
    @GetMapping
    public String listCiternes(Model model) {
        model.addAttribute("citernes", citerneService.listerToutes());
        return "citernes/list";
    }
    
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("citerne", new Citerne());
        model.addAttribute("carburants", carburantService.listerTous());
        return "citernes/form";
    }
    
    @PostMapping("/save")
    public String saveCiterne(@ModelAttribute Citerne citerne) {
        citerneService.save(citerne);
        return "redirect:/citernes";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Citerne citerne = citerneService.findById(id);
        model.addAttribute("citerne", citerne);
        model.addAttribute("carburants", carburantService.listerTous());
        return "citernes/form";
    }
    
    @PostMapping("/update/{id}")
    public String updateCiterne(@PathVariable Integer id, @ModelAttribute Citerne citerne) {
        citerne.setId(id);
        citerneService.update(citerne);
        return "redirect:/citernes";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteCiterne(@PathVariable Integer id) {
        citerneService.delete(id);
        return "redirect:/citernes";
    }
}
