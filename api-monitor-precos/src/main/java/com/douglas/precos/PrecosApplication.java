package com.douglas.precos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Classe principal: é ela que inicia a aplicação Spring Boot.
// Para rodar: mvn spring-boot:run (dentro da pasta api-monitor-precos).
@SpringBootApplication
public class PrecosApplication {

    public static void main(String[] args) {
        SpringApplication.run(PrecosApplication.class, args);
    }
}
