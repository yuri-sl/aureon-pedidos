package io.github.aureon.aureonpedidos.client.dto;

public record ClienteDTO(
        Long codigo,
        String cpf,
        String logradouro,
        String numero,
        String bairro,
        String email,
        String telefone) {
}
