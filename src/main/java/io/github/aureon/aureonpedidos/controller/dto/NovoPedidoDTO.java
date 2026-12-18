package io.github.aureon.aureonpedidos.controller.dto;

import java.util.List;

public record NovoPedidoDTO(
        Long codigoPedido,
        DadosPagamentoDTO dadosPagamento,
        List<ItemPedidoDTO> itens) {

}
