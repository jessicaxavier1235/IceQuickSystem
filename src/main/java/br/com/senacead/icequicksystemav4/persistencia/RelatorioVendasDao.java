package br.com.senacead.icequicksystemav4.persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.time.LocalDate;
import java.util.List;

/**
 * Classe de acesso a dados (DAO) responsável por gerar relatórios de vendas.
 */
public class RelatorioVendasDao {

    private RelatorioVendasDao() {
    }

    /**
     * Retorna todos os pedidos cadastrados no banco
     */
    public static List<Pedido> listarTodos() {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            TypedQuery<Pedido> query = em.createQuery("FROM Pedido", Pedido.class);
            return query.getResultList();
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Retorna pedidos finalizados em uma data específica
     */
    public static List<Pedido> buscarPorData(LocalDate dia) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            TypedQuery<Pedido> query = em.createQuery(
                    "SELECT p FROM Pedido p WHERE DATE(p.criadoEm) = :dia",
                    Pedido.class
            );
            query.setParameter("dia", dia);
            return query.getResultList();
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Soma o total de vendas de uma data
     */
    public static double totalDoDia(LocalDate dia) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            TypedQuery<Double> query = em.createQuery(
                    "SELECT SUM(p.total) FROM Pedido p WHERE DATE(p.criadoEm) = :dia",
                    Double.class
            );
            query.setParameter("dia", dia);
            Double resultado = query.getSingleResult();
            return resultado != null ? resultado : 0.0;
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Conta quantos pedidos foram feitos em uma data
     */
    public static long quantidadePedidosDoDia(LocalDate dia) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            TypedQuery<Long> query = em.createQuery(
                    "SELECT COUNT(p) FROM Pedido p WHERE DATE(p.criadoEm) = :dia",
                    Long.class
            );
            query.setParameter("dia", dia);
            Long resultado = query.getSingleResult();
            return resultado != null ? resultado : 0L;
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

}
