package io.github.aureon.aureonpedidos.client;

import io.github.aureon.aureonpedidos.client.representation.ProdutoRepresentation;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "produtos",url = "${aureon.pedidos.clients.produtos.url}")
public interface ProdutosClient {
    @GetMapping("{codigo}")
    public ResponseEntity<ProdutoRepresentation> obterDados(@PathVariable("codigo") Long codigo);
}
