package io.github.aureon.aureonpedidos.service;

import io.github.aureon.aureonpedidos.controller.dto.NovoPedidoDTO;
import io.github.aureon.aureonpedidos.controller.mappers.PedidoMapper;
import io.github.aureon.aureonpedidos.model.Pedidos;
import io.github.aureon.aureonpedidos.repository.ItempedidoRepository;
import io.github.aureon.aureonpedidos.repository.PedidosRepository;
import io.github.aureon.aureonpedidos.validator.PedidoValidator;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PedidosService {
    private final PedidosRepository pedidosRepository;
    private final ItempedidoRepository itempedidoRepository;
    private final PedidoValidator pedidoValidator;

    public Pedidos criarPedido(Pedidos pedidos){
        pedidosRepository.save(pedidos);
        itempedidoRepository.saveAll(pedidos.getItens());
        return pedidos;
    }
}
