package br.com.senacead.icequicksystemav4.util;

import br.com.senacead.icequicksystemav4.persistencia.JPAUTIL;
import br.com.senacead.icequicksystemav4.persistencia.Sequencia;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

/**
 * Classe utilitária responsável por gerar números sequenciais de pedido
 */
public class GeradorNumeroPedido {

    public static synchronized String gerar() {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            em.getTransaction().begin();

            TypedQuery<Sequencia> query = em.createQuery(
                    "SELECT s FROM Sequencia s WHERE s.nomeSeq = :nome", Sequencia.class);
            query.setParameter("nome", "pedido");

            Sequencia seq;
            try {
                seq = query.getSingleResult();
                seq.setValorAtual(seq.getValorAtual() + 1);
                em.merge(seq);
            } catch (NoResultException e) {

                em.createNativeQuery(
                        "INSERT INTO sequencias (nomeSeq, valorAtual) VALUES (:nome, 1)")
                        .setParameter("nome", "pedido")
                        .executeUpdate();
                seq = new Sequencia("pedido", 1);
            }

            em.getTransaction().commit();

            return String.format("PED-%04d", seq.getValorAtual());
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }
}
