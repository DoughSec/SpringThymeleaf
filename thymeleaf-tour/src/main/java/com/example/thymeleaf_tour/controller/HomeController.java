package com.example.thymeleaf_tour.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @GetMapping("/showFlowerList")
    public String showFlowers(Model model) {

        String[] flowers = {"Rose", "Lily", "Tulip", "Carnation", "Hyacinth"};
        String[] cities = {"NYC", "NJ", "Dallas", "Chicago", "Philadelphia"};

        model.addAttribute("flowers", flowers);
        model.addAttribute("cities", cities);

        return "viewFlowers";
    }

    @GetMapping("/exampleTwo")
    public String exampleTwo(Model model) {

        List<String> providers = List.of(
                "Amazon Web Services",
                "Microsoft Azure",
                "Google Cloud",
                "Alibaba Cloud",
                "IBM Cloud"
        );

        model.addAttribute("message", "Top 5 Cloud Service Providers");
        model.addAttribute("providers", providers);

        return "demoPage";
    }

}
