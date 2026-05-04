package com.example.AvLabBd2.curso.model;


import com.example.AvLabBd2.candidato.model.Candidato;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="curso")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of="id")
public class Curso implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private Integer notaENADE;
    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL)
    private List<Candidato> candidatos = new ArrayList<>();
}
