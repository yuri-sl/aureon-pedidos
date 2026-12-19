package io.github.aureon.aureonpedidos.controller;

import io.github.aureon.aureonpedidos.controller.dto.NovoPedidoDTO;
import io.github.aureon.aureonpedidos.controller.mappers.PedidoMapper;
import io.github.aureon.aureonpedidos.service.PedidosService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/pedidos")
public class PedidosController {
    private final PedidosService pedidosService;
    private final PedidoMapper pedidoMapper;


    @PostMapping
    public ResponseEntity<Object> criar(@RequestBody NovoPedidoDTO dto){
        var pedido = pedidoMapper.map(dto);
        var novoPedidoCriado = pedidosService.criarPedido(pedido);
        return  ResponseEntity.ok(novoPedidoCriado.getCodigo());
    }
}
