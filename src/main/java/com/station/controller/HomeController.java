package com.station.controller;

import com.station.service.CarburantService;
import com.station.service.PompeService;
import com.station.service.CiterneService;
import com.station.service.EmployeService;
import com.station.service.VenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    @Autowired
    private CarburantService carburantService;
    
    @Autowired
    private PompeService pompeService;
    
    @Autowired
    private CiterneService citerneService;
    
    @Autowired
    private EmployeService employeService;
    
    @Autowired
    private VenteService venteService;
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("carburantsCount", carburantService.listerTous().size());
        model.addAttribute("pompesCount", pompeService.listerToutes().size());
        model.addAttribute("citernesCount", citerneService.listerToutes().size());
        model.addAttribute("employesCount", employeService.listerTous().size());
        model.addAttribute("ventesCount", venteService.listerToutes().size());
        return "index";
    }
}
