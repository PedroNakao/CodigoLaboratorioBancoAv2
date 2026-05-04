package com.example.AvLabBd2.candidato.service;

import com.example.AvLabBd2.candidato.model.Candidato;
import com.example.AvLabBd2.candidato.repository.CandidatoRepository;
import com.example.AvLabBd2.curso.model.Curso;
import com.example.AvLabBd2.curso.repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CandidatoService {
    private final CandidatoRepository candidatoRepository;
    private final CursoRepository cursoRepository;

    public Candidato criarCandidato(Long cursoId, Candidato candidato) {
        Curso curso = cursoRepository.findById(cursoId).orElseThrow(()-> new RuntimeException("Curso não encontrado"));
        candidato.setCurso(curso);
        return candidatoRepository.save(candidato);
    }

    //public List<Candidato> listarPorCurso(Long cursoId) {
        //return candidatoRepository.findAllByCursoId(cursoId);
    //}

    //public List<Candidato> listarPorBairro(String bairro) {
        //return candidatoRepository.findAllByBairro(bairro);
    //}

}
