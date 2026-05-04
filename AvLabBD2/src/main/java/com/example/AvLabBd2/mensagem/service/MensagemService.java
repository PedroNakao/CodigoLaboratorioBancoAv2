package com.example.AvLabBd2.mensagem.service;






import com.example.AvLabBd2.desenvolvedora.model.Desenvolvedora;
import com.example.AvLabBd2.desenvolvedora.repository.DesenvolvedoraRepository;
import com.example.AvLabBd2.mensagem.model.Mensagem;
import com.example.AvLabBd2.mensagem.repository.MensagemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MensagemService {
    private final MensagemRepository mensagemRepository;
    private final DesenvolvedoraRepository desenvolvedoraRepository;

    public Mensagem cadastrarMensagem(int desenvolvedoraId, Mensagem mensagem ) {
        Desenvolvedora desenvolvedora = desenvolvedoraRepository.findById(desenvolvedoraId).orElseThrow(()-> new RuntimeException("Desenvolvedora não encontrado"));
        mensagem.setTipoMarca(desenvolvedora);
        return mensagemRepository.save(mensagem);
    }

    public Mensagem buscarMensagem (Long mensagemId){
        return mensagemRepository.getReferenceById(mensagemId);
    }

    public List<Mensagem> listarTodasMensagens(){
        return mensagemRepository.findAll();
    }

}
