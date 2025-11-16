package br.com.senacead.icequicksystemav4.persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * Classe de acesso a dados (DAO) responsável pelas operações CRUD da entidade
 * {@link Produto}.
 */
public class ProdutoDao {

    /**
     * Cadastra um novo produto.
     */
    public static void cadastrar(Produto produto) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(produto);
            em.getTransaction().commit();
            System.out.println("✅ Produto cadastrado: " + produto.getNomeProduto());
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.err.println("❌ Erro ao cadastrar produto: " + e.getMessage());
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Atualiza um produto existente.
     */
    public static void atualizar(Produto produto) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(produto);
            em.getTransaction().commit();
            System.out.println("✏️ Produto atualizado: " + produto.getNomeProduto());
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.err.println("❌ Erro ao atualizar produto: " + e.getMessage());
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Lista produtos. Se incluirInativos for true, lista todos; senão, apenas
     * ativos.
     */
    public static List<Produto> listarTodos(boolean incluirInativos) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            String jpql = incluirInativos
                    ? "SELECT p FROM Produto p"
                    : "SELECT p FROM Produto p WHERE p.ativo = TRUE";
            return em.createQuery(jpql, Produto.class).getResultList();
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Busca um produto pelo ID.
     */
    public static Produto buscarPorId(int id) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            return em.find(Produto.class, id);
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Busca produto por nome.
     */
    public static Produto buscarPorNome(String nomeProduto) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            TypedQuery<Produto> query = em.createQuery(
                    "SELECT p FROM Produto p WHERE LOWER(p.nomeProduto) = LOWER(:nome)",
                    Produto.class
            );
            query.setParameter("nome", nomeProduto);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Busca produtos por nome parcial (para filtro de pesquisa).
     */
    public static List<Produto> listarPorNome(String nomeParcial, boolean incluirInativos) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            String jpql = incluirInativos
                    ? "SELECT p FROM Produto p WHERE LOWER(p.nomeProduto) LIKE LOWER(:nome)"
                    : "SELECT p FROM Produto p WHERE LOWER(p.nomeProduto) LIKE LOWER(:nome) AND p.ativo = TRUE";

            TypedQuery<Produto> query = em.createQuery(jpql, Produto.class);
            query.setParameter("nome", "%" + nomeParcial + "%");
            return query.getResultList();
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Marca um produto como inativo (sem excluir do banco).
     */
    public static void desativarPorNome(String nomeProduto) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            em.getTransaction().begin();

            TypedQuery<Produto> query = em.createQuery(
                    "SELECT p FROM Produto p WHERE LOWER(p.nomeProduto) = LOWER(:nome)",
                    Produto.class
            );
            query.setParameter("nome", nomeProduto);
            query.setMaxResults(1);

            Produto produto = query.getSingleResult();
            if (produto != null) {
                produto.setAtivo(false);
                em.merge(produto);
                System.out.println("🚫 Produto desativado: " + produto.getNomeProduto());
            }

            em.getTransaction().commit();
        } catch (NoResultException e) {
            System.out.println("⚠ Nenhum produto encontrado com nome: " + nomeProduto);
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.err.println("❌ Erro ao desativar produto: " + e.getMessage());
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Verifica se já existe um produto com o nome informado.
     */
    public static boolean existePorNome(String nome) {
        return buscarPorNome(nome) != null;
    }

    /**
     * Verifica se já existe um produto com o mesmo nome, ignorando um ID
     * específico (útil para edição).
     */
    public static boolean existePorNomeExcluindoId(String nome, int idExcluir) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            var q = em.createQuery(
                    "SELECT COUNT(p) FROM Produto p "
                    + "WHERE LOWER(p.nomeProduto) = LOWER(:nome) AND p.idProduto <> :id", Long.class);
            q.setParameter("nome", nome);
            q.setParameter("id", idExcluir);
            return q.getSingleResult() > 0;
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }
}
