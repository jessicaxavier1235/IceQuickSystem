package br.com.senacead.icequicksystemav4.persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 * Classe de acesso a dados (DAO) responsável pelas operações CRUD de Usuário.
 */
public class UsuarioDao {

    /**
     * Cadastra um novo usuário no banco de dados.
     */
    public static void cadastrar(Usuario usuario) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            em.getTransaction().begin();

            // 🔒 Criptografa a senha antes de salvar
            String senhaCriptografada = br.com.senacead.icequicksystemav4.util.Criptografia.getMD5(usuario.getSenhaUsuario());
            usuario.setSenhaUsuario(senhaCriptografada);

            em.persist(usuario);
            em.getTransaction().commit();

            System.out.println("✅ Usuário cadastrado: " + usuario.getLoginUsuario());
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("❌ Erro ao cadastrar usuário: " + e.getMessage());
            throw e;
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Atualiza os dados de um usuário existente.
     */
    public static void atualizar(Usuario usuario) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(usuario);
            em.getTransaction().commit();
            System.out.println("✏️ Usuário atualizado: " + usuario.getLoginUsuario());
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("❌ Erro ao atualizar usuário: " + e.getMessage());
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Marca o usuário como inativo em vez de removê-lo do banco.
     */
    public static void desativarPorLogin(String login) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            em.getTransaction().begin();

            TypedQuery<Usuario> query = em.createQuery(
                    "SELECT u FROM Usuario u WHERE LOWER(u.loginUsuario) = LOWER(:login)",
                    Usuario.class
            );
            query.setParameter("login", login);
            query.setMaxResults(1);

            Usuario usuario = query.getSingleResult();
            if (usuario != null) {
                usuario.setAtivo(false);
                em.merge(usuario);
                System.out.println("🚫 Usuário desativado: " + usuario.getLoginUsuario());
            }

            em.getTransaction().commit();
        } catch (NoResultException e) {
            System.out.println("⚠ Nenhum usuário encontrado com login: " + login);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("❌ Erro ao desativar usuário: " + e.getMessage());
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Lista usuários do sistema. para incluirInativos Se true, lista todos; se
     * false, apenas ativos.
     */
    public static List<Usuario> listarTodos(boolean incluirInativos) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            String jpql = incluirInativos
                    ? "SELECT u FROM Usuario u"
                    : "SELECT u FROM Usuario u WHERE u.ativo = TRUE";
            return em.createQuery(jpql, Usuario.class).getResultList();
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Busca um usuário pelo login exato.
     */
    public static Usuario buscarPorLogin(String login) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            TypedQuery<Usuario> query = em.createQuery(
                    "SELECT u FROM Usuario u WHERE LOWER(u.loginUsuario) = LOWER(:login)",
                    Usuario.class
            );
            query.setParameter("login", login);
            query.setMaxResults(1);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } catch (Exception e) {
            System.err.println("❌ Erro ao buscar usuário: " + e.getMessage());
            return null;
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Busca usuários pelo nome parcial (para pesquisa dinâmica).
     */
    public static List<Usuario> listarPorNome(String nomeParcial) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            TypedQuery<Usuario> query = em.createQuery(
                    "SELECT u FROM Usuario u WHERE LOWER(u.nomeUsuario) LIKE LOWER(:nome) AND u.ativo = TRUE",
                    Usuario.class
            );
            query.setParameter("nome", "%" + nomeParcial + "%");
            return query.getResultList();
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Verifica se já existe um login cadastrado (para evitar duplicidade).
     */
    public static boolean existePorLogin(String login) {
        return buscarPorLogin(login) != null;
    }

    /**
     * Verifica se já existe um login cadastrado, excluindo um ID específico.
     * Útil para evitar duplicidade durante a edição.
     */
    public static boolean existePorLoginExcluindoId(String login, int idIgnorado) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            TypedQuery<Long> q = em.createQuery(
                    "SELECT COUNT(u) FROM Usuario u WHERE LOWER(u.loginUsuario) = LOWER(:login) AND u.idUsuario <> :id",
                    Long.class
            );
            q.setParameter("login", login);
            q.setParameter("id", idIgnorado);
            return q.getSingleResult() > 0L;
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Valida login e senha (autenticação).
     */
    public static Usuario validarLogin(String login, String senha) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            TypedQuery<Usuario> query = em.createQuery(
                    "SELECT u FROM Usuario u WHERE u.loginUsuario = :login AND u.senhaUsuario = :senha AND u.ativo = TRUE",
                    Usuario.class
            );

            query.setParameter("login", login);
            query.setParameter("senha", senha);

            return query.getSingleResult();

        } catch (NoResultException e) {
            return null; // login ou senha incorretos
        } catch (Exception e) {
            System.err.println("❌ Erro ao validar login: " + e.getMessage());
            return null;
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }
}
