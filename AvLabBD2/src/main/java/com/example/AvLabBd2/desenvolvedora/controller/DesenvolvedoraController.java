package com.example.AvLabBd2.desenvolvedora.controller;


import com.example.AvLabBd2.desenvolvedora.model.Desenvolvedora;
import com.example.AvLabBd2.desenvolvedora.service.DesenvolvedoraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;

@Controller
@RequestMapping("/desenvolvedora")
public class DesenvolvedoraController {

    @Autowired
    private DesenvolvedoraService desenvolvedoraService;

    @PostMapping("/oraculo")
    public String carregarCuriosidade(Model modelo, @RequestParam String valor) {
        Desenvolvedora desenvolvedora = desenvolvedoraService.buscarPorNome(valor);
        String curiosidade = desenvolvedoraService.escolheMensagemAleatoria(desenvolvedora.getId());
        modelo.addAttribute("curiosidade", curiosidade);
        return "oraculo";
    }


    @GetMapping
    public String carregarPaginaOraculo(Model modelo){
        try{
            desenvolvedoraService.PreencherDesenvolvedoras();
            desenvolvedoraService.PreencherMicrosoft();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        //modelo.addAttribute("listaParticipantes", participanteService.listarParticipantes());
        return "oraculo";
    }


}
