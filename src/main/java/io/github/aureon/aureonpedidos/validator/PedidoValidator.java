package io.github.aureon.aureonpedidos.validator;

import io.github.aureon.aureonpedidos.client.ClientesClient;
import io.github.aureon.aureonpedidos.client.ProdutosClient;
import io.github.aureon.aureonpedidos.client.dto.ClienteDTO;
import io.github.aureon.aureonpedidos.client.representation.ClienteRepresentation;
import io.github.aureon.aureonpedidos.client.representation.ProdutoRepresentation;
import io.github.aureon.aureonpedidos.model.Pedidos;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class PedidoValidator {

    private final ClientesClient clientesClient;
    private final ProdutosClient produtosClient;

    public void validar(Pedidos pedido){
        validarCliente(pedido.getCodigoCliente());
    }

    private void validarCliente(Long codigoCliente){
        if (codigoCliente == null) {
            throw new IllegalArgumentException("O código do cliente é obrigatório.");
        }
        try {
            ClienteRepresentation cliente = clientesClient.obterPorCodigo(codigoCliente);
            log.info("Cliente validado com sucesso: código {}.", cliente.codigo());
        } catch (FeignException.NotFound e) {
            throw new IllegalArgumentException(
                    "Cliente não encontrado para o código: " + codigoCliente);
        }
    }
}
