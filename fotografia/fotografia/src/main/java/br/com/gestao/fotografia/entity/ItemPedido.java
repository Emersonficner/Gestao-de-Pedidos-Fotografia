package br.com.gestao.fotografia.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "ITEM_PEDIDO")
public class ItemPedido implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "NRO_INT_ITEM_PEDIDO")
	private Long nroIntItemPedido;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "NRO_INT_PEDIDO")
	private Pedido pedido;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "NRO_INT_PRODUTO")
	private Produto produto;

	@Column(name = "QUANTIDADE")
	private Integer quantidade;

	@Column(name = "PRECO_UNITARIO", precision = 10, scale = 2)
	private BigDecimal precoUnitario;

	@Column(name = "PRECO_TOTAL", precision = 10, scale = 2)
	private BigDecimal precoTotal;

	public ItemPedido() {
	}

	public ItemPedido(Long nroIntItemPedido, Pedido pedido, Produto produto, Integer quantidade,
			BigDecimal precoUnitario, BigDecimal precoTotal) {
		super();
		this.nroIntItemPedido = nroIntItemPedido;
		this.pedido = pedido;
		this.produto = produto;
		this.quantidade = quantidade;
		this.precoUnitario = precoUnitario;
		this.precoTotal = precoTotal;
	}

	public Long getNroIntItemPedido() {
		return nroIntItemPedido;
	}

	public void setNroIntItemPedido(Long nroIntItemPedido) {
		this.nroIntItemPedido = nroIntItemPedido;
	}

	public Pedido getPedido() {
		return pedido;
	}

	public void setPedido(Pedido pedido) {
		this.pedido = pedido;
	}

	public Produto getProduto() {
		return produto;
	}

	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	public Integer getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}

	public BigDecimal getPrecoUnitario() {
		return precoUnitario;
	}

	public void setPrecoUnitario(BigDecimal precoUnitario) {
		this.precoUnitario = precoUnitario;
	}

	public BigDecimal getPrecoTotal() {
		return precoTotal;
	}

	public void setPrecoTotal(BigDecimal precoTotal) {
		this.precoTotal = precoTotal;
	}

	@Override
	public int hashCode() {
		return Objects.hash(nroIntItemPedido);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ItemPedido other = (ItemPedido) obj;
		return Objects.equals(nroIntItemPedido, other.nroIntItemPedido);
	}

}
