package com.example.AvLabBd2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class ScreenController {

    @GetMapping
    public String carregaTelaInicial(Model modelo){
        return "telaInicial";
    }
}
