package com.krishna9787.cards;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import com.krishna9787.cards.dto.CardsContactInfoDto;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;

@SpringBootApplication
@EnableFeignClients
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(info = @Info(title = "Cards microservices REST API Documentation", description = "Krishna9787 Cards microservices REST API documentation", version = "v1", contact = @Contact(name = "Krishna Mohanan", email = "abc@xyz.com", url = "http://www.abc.com"), license = @License(name = "Apache 2.0", url = "http://www.xyz.com")), externalDocs = @ExternalDocumentation(description = "Krishna REST API documentation", url = ""))
@EnableConfigurationProperties(value = { CardsContactInfoDto.class })
public class CardsApplication {

	public static void main(String[] args) {
		SpringApplication.run(CardsApplication.class, args);
	}

}
