package br.com.gestao.fotografia.DTO;

import java.math.BigDecimal;

import br.com.gestao.fotografia.entity.ItemPedido;

public class ItemPedidoDTO {

	private Long id;
	private Integer quantidade;
	private BigDecimal valorUnitario;
	private BigDecimal valorTotal;
	private ProdutoDTO produto;

	public ItemPedidoDTO(ItemPedido item) {
		this.id = item.getNroIntItemPedido();
		this.quantidade = item.getQuantidade();
		this.valorUnitario = item.getPrecoUnitario();
		this.valorTotal = item.getPrecoTotal();

		if (item.getProduto() != null) {
			this.produto = new ProdutoDTO(item.getProduto());
		}
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}

	public BigDecimal getValorUnitario() {
		return valorUnitario;
	}

	public void setValorUnitario(BigDecimal valorUnitario) {
		this.valorUnitario = valorUnitario;
	}

	public BigDecimal getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(BigDecimal valorTotal) {
		this.valorTotal = valorTotal;
	}

	public ProdutoDTO getProduto() {
		return produto;
	}

	public void setProduto(ProdutoDTO produto) {
		this.produto = produto;
	}

}
