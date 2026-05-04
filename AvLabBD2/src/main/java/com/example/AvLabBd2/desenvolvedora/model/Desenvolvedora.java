package com.example.AvLabBd2.desenvolvedora.model;

import com.example.AvLabBd2.mensagem.model.Mensagem;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name="desenvolvedora")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Desenvolvedora implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="id")
    private int id;
    private String nome;
    @OneToMany(mappedBy = "tipoMarca", cascade = CascadeType.ALL)
    private List<Mensagem> mensagens;

}
