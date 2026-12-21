package io.github.aureon.aureonpedidos.client;

import io.github.aureon.aureonpedidos.model.Pedidos;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Slf4j//Libera uso de log
public class ServicoBancarioClient {

    public String solicitarPagamento(Pedidos pedidos){
        log.info("Solicitando pagamento para o pedido de código: {}.",pedidos.getCodigo());
      return UUID.randomUUID().toString();
    };
}
