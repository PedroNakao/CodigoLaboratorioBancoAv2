package com.example.AvLabBd2.candidato.model;


import com.example.AvLabBd2.curso.model.Curso;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="candidato")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Candidato implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="id")
    private int id;
    private String nomeCompleto;
    private String email;
    private String bairro;
    private LocalDate dataCadastro;
    private LocalDateTime horaCadastro;
    private boolean receberMensagem;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id")
    private Curso curso;
}
