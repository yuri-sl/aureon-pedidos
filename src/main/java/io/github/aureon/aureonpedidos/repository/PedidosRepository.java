package io.github.aureon.aureonpedidos.repository;

import io.github.aureon.aureonpedidos.model.Pedidos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidosRepository extends JpaRepository<Pedidos,Long> {
}
