package com.example.AvLabBd2.mensagem.model;


import com.example.AvLabBd2.desenvolvedora.model.Desenvolvedora;
import com.example.AvLabBd2.historicoMensagem.model.HistoricoMensagem;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name="mensagem")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Mensagem implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="id")
    private int id;
    private String texto;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "desenvolvedora_id")
    private Desenvolvedora tipoMarca;

    @OneToMany(mappedBy = "mensagem")
    private List<HistoricoMensagem> historicos;

}
