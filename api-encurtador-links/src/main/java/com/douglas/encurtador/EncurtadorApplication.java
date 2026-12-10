package com.douglas.encurtador;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Classe principal: é ela que inicia a aplicação Spring Boot.
// Para rodar: mvn spring-boot:run (dentro da pasta api-encurtador-links).
@SpringBootApplication
public class EncurtadorApplication {

    public static void main(String[] args) {
        SpringApplication.run(EncurtadorApplication.class, args);
    }
}
