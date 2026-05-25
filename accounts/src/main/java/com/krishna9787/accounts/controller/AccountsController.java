package com.krishna9787.accounts.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.krishna9787.accounts.constants.AccountConstants;
import com.krishna9787.accounts.dto.AccountsContactInfoDto;
import com.krishna9787.accounts.dto.CustomerDto;
import com.krishna9787.accounts.dto.ErrorResponseDto;
import com.krishna9787.accounts.dto.ResponseDto;
import com.krishna9787.accounts.service.IAccountsService;

import io.github.resilience4j.retry.annotation.Retry;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;

@RestController
@RequestMapping(path = "/api", produces = { MediaType.APPLICATION_JSON_VALUE })
@Validated
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@Tag(name = "CURD REST APIs for Accounts", description = "description")
public class AccountsController {
        Logger logger = LoggerFactory.getLogger(AccountsController.class);
        private IAccountsService accountsService;

        public AccountsController(IAccountsService accountsService) {
                this.accountsService = accountsService;
        }

        @Value("${build.version}")
        private String buildVersion;

        @Autowired
        private Environment environment;

        @Autowired
        private AccountsContactInfoDto accountsContactInfoDto;

        @Operation(summary = "Create Account Rest API", description = "REST API to create new Customer and Account inside Krishna")
        @ApiResponse(responseCode = "201", description = "HTTP Status Created")
        @PostMapping(path = "/create")
        public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto) {
                accountsService.createAccount(customerDto);
                return ResponseEntity
                                .status(HttpStatus.CREATED)
                                .body(new ResponseDto(AccountConstants.STATUS_201, AccountConstants.MESSAGE_201));
        }

        @Operation(summary = "Get Account details", description = "Rest API to fetch account details")
        @GetMapping("/fetch")
        public ResponseEntity<CustomerDto> fetchAccountDetails(
                        @RequestParam @Pattern(regexp = "$|[0-9]{10}", message = "Account Number should be 10 digit") String mobileNumber) {
                CustomerDto customerDto = accountsService.fetchAccount(mobileNumber);

                return ResponseEntity
                                .status(HttpStatus.OK)
                                .body(customerDto);
        }

        @Operation(summary = "Update Account details", description = "Rest API to update account details")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", description = "HTTP Status OK"),
                        @ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
        })
        @PutMapping("/update")
        public ResponseEntity<ResponseDto> updateAccountDetails(@Valid @RequestBody CustomerDto customerDto) {
                boolean isUpdated = accountsService.updateAccount(customerDto);

                if (isUpdated) {
                        return ResponseEntity
                                        .status(HttpStatus.OK)
                                        .body(new ResponseDto(AccountConstants.STATUS_200,
                                                        AccountConstants.MESSAGE_200));
                } else {
                        return ResponseEntity
                                        .status(HttpStatus.INTERNAL_SERVER_ERROR)
                                        .body(new ResponseDto(AccountConstants.STATUS_500,
                                                        AccountConstants.MESSAGE_500));
                }
        }

        @Operation(summary = "Delete Account details", description = "Rest API to delete account details")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", description = "HTTP Status OK"),
                        @ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error")
        })
        @DeleteMapping(path = "/delete")
        public ResponseEntity<ResponseDto> deleteAccountDetails(
                        @RequestParam @Pattern(regexp = "$|[0-9]{10}", message = "Account Number should be 10 digit") String mobileNumber) {
                boolean isDeleted = accountsService.deleteAccount(mobileNumber);

                if (isDeleted) {
                        return ResponseEntity
                                        .status(HttpStatus.OK)
                                        .body(new ResponseDto(AccountConstants.STATUS_200,
                                                        AccountConstants.MESSAGE_200));
                } else {
                        return ResponseEntity
                                        .status(HttpStatus.INTERNAL_SERVER_ERROR)
                                        .body(new ResponseDto(AccountConstants.STATUS_500,
                                                        AccountConstants.MESSAGE_500));
                }
        }

        @Operation(summary = "Fetch build version", description = "Rest API fetch build version")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", description = "HTTP Status OK"),
                        @ApiResponse(responseCode = "500", description = "Internal Server Error")
        })
        @GetMapping("/build-version")
        public String getBuildVersion() {
                return buildVersion;
                // return ResponseEntity
                // .status(HttpStatus.OK)
                // .body(buildVersion);
        }

        @Operation(summary = "Fetch Java Version", description = "REST API to fetch java version")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", description = "HTTP status OK"),
                        @ApiResponse(responseCode = "500", description = "Internal Server Error")
        })
        @Retry(name = "getJavaVersion", fallbackMethod = "getJavaVersionFallback")
        @GetMapping("/java-version")
        public ResponseEntity<String> getJavaVersion() {
                logger.debug("getJavaVersion() method invoked");
                System.out.println(environment.getProperty("MAVEN_HOME"));
                return ResponseEntity
                                .status(HttpStatus.OK)
                                .body(environment.getProperty("MAVEN_HOME"));
        }

        public ResponseEntity<String> getJavaVersionFallback(Throwable throwable) {
                logger.debug("getJavaVersionFallback method invoked");
                return ResponseEntity
                                .status(HttpStatus.OK)
                                .body("0.9");
        }

        @Operation(summary = "Contact info details", description = "Rest API to get accounts contact info")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", description = "Http response ok"),
                        @ApiResponse(responseCode = "500", description = "Internal Server Error")
        })
        @GetMapping(path = "/contact-info")
        public ResponseEntity<AccountsContactInfoDto> getContactInfo() {
                return ResponseEntity
                                .status(HttpStatus.OK)
                                .body(accountsContactInfoDto);
        }
}
