package com.example.AvLabBd2.mensagem.repository;

import com.example.AvLabBd2.mensagem.model.Mensagem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MensagemRepository extends JpaRepository<Mensagem,Long> {
    List<Mensagem> findByTipoMarcaId(int desenvolvedoraId);

    //Trigger de bloqueio de UPDATE
    //Trigger de bloqueio de DELETE
    //Trigger de controle 3 últimas ocorrências (INSERT)
    //Procedure de cadastro de mensagem com geração de ID por modularização
    //Receber o videogame escolhido (marca) e retornar uma curiosidade aleatoria
    //Garantir que não repita as três últimas usadas
    //procedure para carregar arquivos txt
    //procedure para gerenciar fila de 3 históricos
    //Mais alguns...(ver no Claude)

}
