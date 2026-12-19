package io.github.aureon.aureonpedidos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "item_pedido")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemPedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;
    @JoinColumn(name = "codigo_pedido")
    @ManyToOne
    private Pedidos pedidos;
    @Column(name = "codigo_produto")
    private Long codigoProduto;
    @Column(name = "quantidade")
    private Integer quantidade;
    @Column(name = "valor_unitario",precision = 16, scale = 2)
    private BigDecimal valorUnitario;
}
