package com.lqa.controllers;

import com.lqa.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller 
public class HomeController {

    @Autowired 
    private CategoryService cateService;

    @RequestMapping("/")  
    public String index(Model model) {
        model.addAttribute("categories", this.cateService.getCates());
        return "index";  
    }
}