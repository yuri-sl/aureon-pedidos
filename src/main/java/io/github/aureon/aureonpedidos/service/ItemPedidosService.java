package io.github.aureon.aureonpedidos.service;

import io.github.aureon.aureonpedidos.repository.ItempedidoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ItemPedidosService {
    private final ItempedidoRepository itempedidoRepository;
}
