package io.github.aureon.aureonpedidos.controller.mappers;

import io.github.aureon.aureonpedidos.controller.dto.ItemPedidoDTO;
import io.github.aureon.aureonpedidos.model.ItemPedido;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ItemPedidoMapper {

    ItemPedido map(ItemPedidoDTO dto);
}
