package io.github.aureon.aureonpedidos.service;

import io.github.aureon.aureonpedidos.client.ServicoBancarioClient;
import io.github.aureon.aureonpedidos.controller.dto.NovoPedidoDTO;
import io.github.aureon.aureonpedidos.controller.mappers.PedidoMapper;
import io.github.aureon.aureonpedidos.model.Pedidos;
import io.github.aureon.aureonpedidos.repository.ItempedidoRepository;
import io.github.aureon.aureonpedidos.repository.PedidosRepository;
import io.github.aureon.aureonpedidos.validator.PedidoValidator;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PedidosService {
    private final PedidosRepository pedidosRepository;
    private final ItempedidoRepository itempedidoRepository;
    private final PedidoValidator pedidoValidator;
    private final ServicoBancarioClient servicoBancarioClient;

    @Transactional
    public Pedidos criarPedido(Pedidos pedidos){
        pedidoValidator.validar(pedidos);
        enviarSolicitacaoPagamento(pedidos);
        realizarPersistencia(pedidos);
        return pedidos;
    }

    private void realizarPersistencia(Pedidos pedidos) {
        String chavePagamento = servicoBancarioClient.solicitarPagamento(pedidos);
        pedidos.setChave_pagamento(chavePagamento);
    }

    private void enviarSolicitacaoPagamento(Pedidos pedidos) {
        pedidosRepository.save(pedidos);// Aqui sincroniza o pedido com o banco. Todas as alterações posteriores que forem feitas aqui
        // Já serão feitas automaticamente no banco também por causa do @Transactional.
        itempedidoRepository.saveAll(pedidos.getItens());
    }
}
