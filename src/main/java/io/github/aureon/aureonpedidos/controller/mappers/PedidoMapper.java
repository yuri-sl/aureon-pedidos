package io.github.aureon.aureonpedidos.controller.mappers;

import ch.qos.logback.core.model.ComponentModel;
import io.github.aureon.aureonpedidos.controller.dto.ItemPedidoDTO;
import io.github.aureon.aureonpedidos.controller.dto.NovoPedidoDTO;
import io.github.aureon.aureonpedidos.model.ItemPedido;
import io.github.aureon.aureonpedidos.model.Pedidos;
import io.github.aureon.aureonpedidos.model.StatusPedido;
import org.jspecify.annotations.NonNull;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Mapper(componentModel = "spring")
public interface PedidoMapper {
    ItemPedidoMapper ITEM_PEDIDO_MAPPER = Mappers.getMapper(ItemPedidoMapper.class);

    //source => itens em NovoPedidoDTO,
    @Mapping(source = "itens",target = "itens", qualifiedByName = "mapItens")
    Pedidos map(NovoPedidoDTO dto);


    @Named("mapItens")
    default List<ItemPedido> mapItens(List<ItemPedidoDTO> itens){
        return itens.stream().map(ITEM_PEDIDO_MAPPER::map).toList();
    }


    @AfterMapping
    default void afterMapping(@MappingTarget Pedidos pedidos){
        pedidos.setStatus(StatusPedido.REALIZADO);
        pedidos.setDataPedido(LocalDateTime.now());

        var total = calcularTotal(pedidos);

        pedidos.setTotal(total);

        pedidos.getItens().forEach(i -> {
            i.setPedidos(pedidos);
        });
    }

    private static @NonNull BigDecimal calcularTotal(Pedidos pedidos) {
        var total = pedidos.getItens().stream().map(item ->
            item.getValorUnitario().multiply(BigDecimal.valueOf(item.getQuantidade()))
        ).reduce(BigDecimal.ZERO, BigDecimal::add).abs();
        return total;
    }
}
