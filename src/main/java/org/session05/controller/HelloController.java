package org.session05.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping ({"/","/hello"})
public class HelloController {
    @GetMapping
    public String hello(Model model){
        model.addAttribute("name","Trieu Quoc Binh");
        model.addAttribute("list", "Hom nay la: ");
        model.addAttribute("data", "Thu Nam");
        return "home";
    }
}


