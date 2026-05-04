package com.example.AvLabBd2.historicoMensagem.controller;


import com.example.AvLabBd2.historicoMensagem.repository.HistoricoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/historico")
public class HistoricoController {
    @Autowired
    private HistoricoRepository historicoRepository;
}
