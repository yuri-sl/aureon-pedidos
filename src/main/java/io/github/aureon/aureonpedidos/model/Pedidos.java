package io.github.aureon.aureonpedidos.model;

import io.github.aureon.aureonpedidos.controller.dto.DadosPagamentoDTO;
import io.github.aureon.aureonpedidos.controller.dto.ItemPedidoDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "pedidos")
@AllArgsConstructor
@Data
@NoArgsConstructor
public class Pedidos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    @Column(name = "codigo_cliente",nullable = false)
    private Long codigoCliente;

    @Column(name = "data_pedido",nullable = false)
    private LocalDateTime dataPedido;

    @Column(name = "total", precision = 16, scale = 2)
    private BigDecimal total;

    @Column(name = "chave_pagamento")
    private String chave_pagamento;

    @Column(name = "observacoes")
    private String observacoes;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private StatusPedido status;

    @Column(name = "codigo_rastreio")
    private String codigoRastreio;

    @Column(name = "url_nf")
    private String urlNotaFiscal;

    //Indica que não é um campo do banco
    @Transient
    private DadosPagamento dadosPagamento;

    @OneToMany(mappedBy = "pedidos")
    private List<ItemPedido> itens;
}
