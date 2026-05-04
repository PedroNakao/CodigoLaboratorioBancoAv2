package com.example.AvLabBd2.historicoMensagem.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.stereotype.Repository;

@Repository
public class HistoricoRepositoryImpl implements HistoricoInterfaceExtra {
    @PersistenceContext
    private EntityManager entityManager;

    public int[] pegarMensagensRecentes(int tipoMarca) {
        StoredProcedureQuery query = entityManager
                .createNamedStoredProcedureQuery("pegarMensagensRecentes");

        query.setParameter("tipoMarca", tipoMarca);
        query.execute();

        int msg1 = (Integer) query.getOutputParameterValue("mensagem1");
        int msg2 = (Integer) query.getOutputParameterValue("mensagem2");
        int msg3 = (Integer) query.getOutputParameterValue("mensagem3");

        return new int[]{msg1, msg2, msg3};
    }
}
