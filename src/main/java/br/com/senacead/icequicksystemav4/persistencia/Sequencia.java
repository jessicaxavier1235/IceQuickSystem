package br.com.senacead.icequicksystemav4.persistencia;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidade que representa um contador de sequência genérico no sistema.
 */
@Entity
@Table(name = "sequencias")
public class Sequencia {

    @Id
    private String nomeSeq;
    private int valorAtual;

    public Sequencia() {
    }

    public Sequencia(String nomeSeq, int valorAtual) {
        this.nomeSeq = nomeSeq;
        this.valorAtual = valorAtual;
    }

    public String getNomeSeq() {
        return nomeSeq;
    }

    public void setNomeSeq(String nomeSeq) {
        this.nomeSeq = nomeSeq;
    }

    public int getValorAtual() {
        return valorAtual;
    }

    public void setValorAtual(int valorAtual) {
        this.valorAtual = valorAtual;
    }
}
