package com.example.AvLabBd2.historicoMensagem.service;


import com.example.AvLabBd2.desenvolvedora.repository.DesenvolvedoraRepository;
import com.example.AvLabBd2.historicoMensagem.repository.HistoricoRepository;
import com.example.AvLabBd2.mensagem.repository.MensagemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HistoricoService {
    private final DesenvolvedoraRepository desenvolvedoraRepository;
    private final MensagemRepository mensagemRepository;
    private final HistoricoRepository historicoRepository;


}
