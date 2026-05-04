package com.example.AvLabBd2.desenvolvedora.repository;

import com.example.AvLabBd2.desenvolvedora.model.Desenvolvedora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface DesenvolvedoraRepository extends JpaRepository<Desenvolvedora,Integer> {
    Optional<Desenvolvedora> findByNome(String nome);

    @Query(value = "SELECT dbo.fn_escolheMensagem(?1,?2,?3,?4)", nativeQuery = true)
    String escolhaMensagemAleatoria(int tipoMarca, int idMensagem1, int idMensagem2, int idMensagem3);
}
