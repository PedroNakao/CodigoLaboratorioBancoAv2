package com.example.AvLabBd2.historicoMensagem.model;

import com.example.AvLabBd2.mensagem.model.Mensagem;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name="historico")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@NamedStoredProcedureQuery(
        name = "pegarMensagensRecentes",
        procedureName = "dbo.sp_pegarMensagensRecentes",
        parameters = {
                @StoredProcedureParameter(mode = ParameterMode.IN,  name = "tipoMarca",  type = Integer.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "mensagem1",  type = Integer.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "mensagem2",  type = Integer.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "mensagem3",  type = Integer.class)
        }
)
public class HistoricoMensagem implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="id")
    private int id;

    @ManyToOne
    @JoinColumn(name = "mensagem_id", nullable = false)
    private Mensagem mensagem;

    @Column(name = "dataExibicao", nullable = false, updatable = false)
    private LocalDateTime dataExibicao;

}
