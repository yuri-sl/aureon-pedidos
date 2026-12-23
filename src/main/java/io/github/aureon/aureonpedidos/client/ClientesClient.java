package io.github.aureon.aureonpedidos.client;

import io.github.aureon.aureonpedidos.client.dto.ClienteDTO;
import io.github.aureon.aureonpedidos.client.representation.ClienteRepresentation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "clientes", url = "${aureon.pedidos.clients.clientes.url}")
public interface ClientesClient {

    @GetMapping("/cliente/{codigo}")
    ClienteRepresentation obterPorCodigo(@PathVariable("codigo") Long codigo);
}
