package br.com.gestao.fotografia.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import br.com.gestao.fotografia.enumattribute.EtapaPedidoEnumConverter;
import br.com.gestao.fotografia.enumattribute.FormaPagamentoEnumConverter;
import br.com.gestao.fotografia.enumattribute.IndExcluidoEnumConverter;
import br.com.gestao.fotografia.enumattribute.IndSituacaoPedidoEnumConverter;
import br.com.gestao.fotografia.enumattribute.PrioridadeEnumConverter;
import br.com.gestao.fotografia.enums.EtapaPedidoEnum;
import br.com.gestao.fotografia.enums.FormaPagamentoEnum;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;
import br.com.gestao.fotografia.enums.IndSituacaoPedidoEnum;
import br.com.gestao.fotografia.enums.PrioridadeEnum;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "PEDIDO")
public class Pedido implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "NRO_INT_PEDIDO")
	private Long nroIntPedido;

	@Column(name = "NRO_PEDIDO")
	private Long nroPedido;

	@Column(name = "PRIORIDADE")
	@Convert(converter = PrioridadeEnumConverter.class)
	private PrioridadeEnum prioridade;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "CLIENTE")
	private Cliente cliente;

	@OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "pedido")
	private List<ItemPedido> itens = new ArrayList<>();

	@Column(name = "DTH_EMISSAO")
	private LocalDateTime dthEmissao;

	@Column(name = "DTH_ENTREGA_CONTRATADA")
	private LocalDateTime dthEntregaContratada;

	@Column(name = "DTH_FIM")
	private LocalDateTime dthFim;

	@Column(name = "COD_ETAPA")
	@Convert(converter = EtapaPedidoEnumConverter.class)
	private EtapaPedidoEnum etapa;

	@Column(name = "OBS", columnDefinition = "TEXT")
	private String observacoes;

	@Column(name = "VLR_TOTAL_PRODUTOS")
	private BigDecimal vlrTotalProdutos = BigDecimal.ZERO;

	@Column(name = "VLR_DESCONTO")
	private BigDecimal vlrDesconto;

	@Column(name = "VLR_TOTAL_PEDIDO")
	private BigDecimal vlrTotalPedido;

	@Column(name = "IND_FORMA_PAGAMENTO")
	@Convert(converter = FormaPagamentoEnumConverter.class)
	private FormaPagamentoEnum formaPagamento;

	@Column(name = "IND_SITUACAO")
	@Convert(converter = IndSituacaoPedidoEnumConverter.class)
	private IndSituacaoPedidoEnum situacao;

	@Column(name = "IND_EXCLUIR_S_N")
	@Convert(converter = IndExcluidoEnumConverter.class)
	private IndExcluidoEnum indExcluido = IndExcluidoEnum.NAO;

	public Pedido() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Pedido(Long nroIntPedido, Long nroPedido, PrioridadeEnum prioridade, Cliente cliente, List<ItemPedido> itens,
			LocalDateTime dthEmissao, LocalDateTime dthEntregaContratada, LocalDateTime dthFim, EtapaPedidoEnum etapa,
			String observacoes, BigDecimal vlrTotalProdutos, BigDecimal vlrDesconto, BigDecimal vlrTotalPedido,
			FormaPagamentoEnum formaPagamento, IndSituacaoPedidoEnum situacao, IndExcluidoEnum indExcluido) {
		super();
		this.nroIntPedido = nroIntPedido;
		this.nroPedido = nroPedido;
		this.prioridade = prioridade;
		this.cliente = cliente;
		this.itens = itens;
		this.dthEmissao = dthEmissao;
		this.dthEntregaContratada = dthEntregaContratada;
		this.dthFim = dthFim;
		this.etapa = etapa;
		this.observacoes = observacoes;
		this.vlrTotalProdutos = vlrTotalProdutos;
		this.vlrDesconto = vlrDesconto;
		this.vlrTotalPedido = vlrTotalPedido;
		this.formaPagamento = formaPagamento;
		this.situacao = situacao;
		this.indExcluido = indExcluido;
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

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public List<ItemPedido> getItens() {
		return itens;
	}

	public void setItens(List<ItemPedido> itens) {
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

	@Override
	public int hashCode() {
		return (nroIntPedido == null ? 0 : nroIntPedido.hashCode());
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Pedido))
			return false;
		Pedido other = (Pedido) obj;
		return nroIntPedido != null && nroIntPedido.equals(other.nroIntPedido);
	}
}
