package io.github.aureon.aureonpedidos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AureonPedidosApplication {

    public static void main(String[] args) {
        SpringApplication.run(AureonPedidosApplication.class, args);
    }

}
