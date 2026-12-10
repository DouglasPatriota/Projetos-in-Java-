package com.douglas.presentes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Classe principal: é ela que inicia a aplicação Spring Boot.
// Para rodar: mvn spring-boot:run (dentro da pasta api-lista-presentes).
@SpringBootApplication
public class PresentesApplication {

    public static void main(String[] args) {
        SpringApplication.run(PresentesApplication.class, args);
    }
}
