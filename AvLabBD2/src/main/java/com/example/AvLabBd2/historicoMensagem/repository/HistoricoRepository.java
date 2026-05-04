package com.example.AvLabBd2.historicoMensagem.repository;

import com.example.AvLabBd2.historicoMensagem.model.HistoricoMensagem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoricoRepository  extends JpaRepository<HistoricoMensagem,Integer>, HistoricoInterfaceExtra  {
}
