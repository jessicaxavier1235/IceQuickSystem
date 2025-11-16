package br.com.senacead.icequicksystemav4.persistencia;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

/**
 * Entidade que representa um item individual pertencente a um Pedido}.
 */
@Entity
@Table(name = "itens_pedido")
public class ItemPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idItem;
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;
    private int qtdePedidaProduto;
    private double precoUnitario;

    public ItemPedido() {
    }

    public ItemPedido(int idItem, Produto produto, int qtdePedidaProduto, double precoUnitario) {
        this.idItem = idItem;
        this.produto = produto;
        this.qtdePedidaProduto = qtdePedidaProduto;
        this.precoUnitario = precoUnitario;
    }

    public ItemPedido(Produto produto, int qtdePedidaProduto, double precoUnitario) {
        this.produto = produto;
        this.qtdePedidaProduto = qtdePedidaProduto;
        this.precoUnitario = precoUnitario;
    }

    public int getIdItem() {
        return idItem;
    }

    public void setIdItem(int idItem) {
        this.idItem = idItem;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public int getQtdePedidaProduto() {
        return qtdePedidaProduto;
    }

    public void setQtdePedidaProduto(int qtdePedidaProduto) {
        this.qtdePedidaProduto = qtdePedidaProduto;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    @Transient
    public double getSubtotal() {
        return this.qtdePedidaProduto * this.precoUnitario;
    }

    @Override
    public String toString() {
        return produto.getNomeProduto() + " x" + qtdePedidaProduto
                + " = R$ " + String.format("%.2f", getSubtotal());
    }
}
