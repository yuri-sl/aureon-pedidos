package io.github.aureon.aureonpedidos.model;

import io.github.aureon.aureonpedidos.controller.dto.TipoPagamento;
import lombok.Data;

@Data
public class DadosPagamento {
    private String dados;
    private TipoPagamento tipoPagamento;
}
