package com.krishna9787.loans;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import com.krishna9787.loans.dto.LoansContactInfoDto;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(info = @Info(title = "Loans microservices REST API Documentation", description = "Krishna9787 Loans microservices REST API Documentation", version = "v1", contact = @Contact(name = "Krishna Mohanan", email = "abc@xyz.com", url = "www.abc.com"), license = @License(name = "Apache2.0", url = "http://www.xyz.com")), externalDocs = @ExternalDocumentation(description = "Krishna REST API Documentation", url = ""))
@EnableConfigurationProperties(value = { LoansContactInfoDto.class })
@EnableFeignClients
public class LoansApplication {

	public static void main(String[] args) {
		SpringApplication.run(LoansApplication.class, args);
	}

}
