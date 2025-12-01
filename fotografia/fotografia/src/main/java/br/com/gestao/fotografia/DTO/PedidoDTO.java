package br.com.gestao.fotografia.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import br.com.gestao.fotografia.entity.Pedido;
import br.com.gestao.fotografia.enums.EtapaPedidoEnum;
import br.com.gestao.fotografia.enums.FormaPagamentoEnum;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;
import br.com.gestao.fotografia.enums.IndSituacaoPedidoEnum;
import br.com.gestao.fotografia.enums.PrioridadeEnum;

public class PedidoDTO {

	private Long nroIntPedido;
	private Long nroPedido;

	private PrioridadeEnum prioridade;
	private ClienteDTO cliente;
	private List<ItemPedidoDTO> itens;

	private LocalDateTime dthEmissao;
	private LocalDateTime dthEntregaContratada;
	private LocalDateTime dthFim;

	private EtapaPedidoEnum etapa;
	private String observacoes;

	private BigDecimal vlrTotalProdutos;
	private BigDecimal vlrDesconto;
	private BigDecimal vlrTotalPedido;

	private FormaPagamentoEnum formaPagamento;
	private IndSituacaoPedidoEnum situacao;
	private IndExcluidoEnum indExcluido;

	public PedidoDTO(Pedido pedido) {
		this.nroIntPedido = pedido.getNroIntPedido();
		this.nroPedido = pedido.getNroPedido();
		this.prioridade = pedido.getPrioridade();

		this.cliente = new ClienteDTO(pedido.getCliente());

		this.itens = pedido.getItens().stream().map(ItemPedidoDTO::new).toList();

		this.dthEmissao = pedido.getDthEmissao();
		this.dthEntregaContratada = pedido.getDthEntregaContratada();
		this.dthFim = pedido.getDthFim();

		this.etapa = pedido.getEtapa();
		this.observacoes = pedido.getObservacoes();

		this.vlrTotalProdutos = pedido.getVlrTotalProdutos();
		this.vlrDesconto = pedido.getVlrDesconto();
		this.vlrTotalPedido = pedido.getVlrTotalPedido();

		this.formaPagamento = pedido.getFormaPagamento();
		this.situacao = pedido.getSituacao();
		this.indExcluido = pedido.getIndExcluido();
	}

	public Long getNroIntPedido() {
		return nroIntPedido;
	}

	public void setNroIntPedido(Long nroIntPedido) {
		this.nroIntPedido = nroIntPedido;
	}

	public Long getNroPedido() {
		return nroPedido;
	}

	public void setNroPedido(Long nroPedido) {
		this.nroPedido = nroPedido;
	}

	public PrioridadeEnum getPrioridade() {
		return prioridade;
	}

	public void setPrioridade(PrioridadeEnum prioridade) {
		this.prioridade = prioridade;
	}

	public ClienteDTO getCliente() {
		return cliente;
	}

	public void setCliente(ClienteDTO cliente) {
		this.cliente = cliente;
	}

	public List<ItemPedidoDTO> getItens() {
		return itens;
	}

	public void setItens(List<ItemPedidoDTO> itens) {
		this.itens = itens;
	}

	public LocalDateTime getDthEmissao() {
		return dthEmissao;
	}

	public void setDthEmissao(LocalDateTime dthEmissao) {
		this.dthEmissao = dthEmissao;
	}

	public LocalDateTime getDthEntregaContratada() {
		return dthEntregaContratada;
	}

	public void setDthEntregaContratada(LocalDateTime dthEntregaContratada) {
		this.dthEntregaContratada = dthEntregaContratada;
	}

	public LocalDateTime getDthFim() {
		return dthFim;
	}

	public void setDthFim(LocalDateTime dthFim) {
		this.dthFim = dthFim;
	}

	public EtapaPedidoEnum getEtapa() {
		return etapa;
	}

	public void setEtapa(EtapaPedidoEnum etapa) {
		this.etapa = etapa;
	}

	public String getObservacoes() {
		return observacoes;
	}

	public void setObservacoes(String observacoes) {
		this.observacoes = observacoes;
	}

	public BigDecimal getVlrTotalProdutos() {
		return vlrTotalProdutos;
	}

	public void setVlrTotalProdutos(BigDecimal vlrTotalProdutos) {
		this.vlrTotalProdutos = vlrTotalProdutos;
	}

	public BigDecimal getVlrDesconto() {
		return vlrDesconto;
	}

	public void setVlrDesconto(BigDecimal vlrDesconto) {
		this.vlrDesconto = vlrDesconto;
	}

	public BigDecimal getVlrTotalPedido() {
		return vlrTotalPedido;
	}

	public void setVlrTotalPedido(BigDecimal vlrTotalPedido) {
		this.vlrTotalPedido = vlrTotalPedido;
	}

	public FormaPagamentoEnum getFormaPagamento() {
		return formaPagamento;
	}

	public void setFormaPagamento(FormaPagamentoEnum formaPagamento) {
		this.formaPagamento = formaPagamento;
	}

	public IndSituacaoPedidoEnum getSituacao() {
		return situacao;
	}

	public void setSituacao(IndSituacaoPedidoEnum situacao) {
		this.situacao = situacao;
	}

	public IndExcluidoEnum getIndExcluido() {
		return indExcluido;
	}

	public void setIndExcluido(IndExcluidoEnum indExcluido) {
		this.indExcluido = indExcluido;
	}

}
