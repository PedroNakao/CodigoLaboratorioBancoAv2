package com.example.AvLabBd2.candidato.repository;

import com.example.AvLabBd2.candidato.model.Candidato;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CandidatoRepository extends JpaRepository<Candidato,Long> {
    List<Candidato> findByCursoId(Long cursoId);
}
