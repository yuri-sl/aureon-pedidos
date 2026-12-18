package io.github.aureon.aureonpedidos.controller.mappers;

import io.github.aureon.aureonpedidos.controller.dto.NovoPedidoDTO;
import io.github.aureon.aureonpedidos.model.Pedidos;

public interface PedidoMapper {
    Pedidos map(NovoPedidoDTO dto);
}
