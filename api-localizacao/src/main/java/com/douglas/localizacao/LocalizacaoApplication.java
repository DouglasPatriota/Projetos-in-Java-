package com.douglas.localizacao;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Classe principal: é ela que inicia a aplicação Spring Boot.
// Para rodar: mvn spring-boot:run (dentro da pasta api-localizacao).
@SpringBootApplication
public class LocalizacaoApplication {

    public static void main(String[] args) {
        SpringApplication.run(LocalizacaoApplication.class, args);
    }
}
