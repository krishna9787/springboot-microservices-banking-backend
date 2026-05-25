package com.krishna9787.accounts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;

import com.krishna9787.accounts.dto.AccountsContactInfoDto;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;

@SpringBootApplication
@EnableFeignClients
@OpenAPIDefinition(info = @Info(title = "Accounts microservice REST API Documentation", description = "Krishna9787 Accounts microservices REST API Documentation", version = "v1", contact = @Contact(name = "Krishna Mohanan", email = "krishnamohanan@gmail.com", url = "test@abc.com"), license = @License(name = "Apache2.0", url = "http://abc:8080.com")), externalDocs = @ExternalDocumentation(description = "Krishna microservices REST API documentation", url = ""))
@EnableConfigurationProperties(value = { AccountsContactInfoDto.class })
public class AccountsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
	}
}
