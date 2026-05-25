package com.krishna9787.cards.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.krishna9787.cards.constants.CardsConstants;
import com.krishna9787.cards.dto.CardsContactInfoDto;
import com.krishna9787.cards.dto.CardsDto;
import com.krishna9787.cards.dto.ErrorResponseDto;
import com.krishna9787.cards.dto.ResponseDto;
import com.krishna9787.cards.service.ICardService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping(path = "/api", produces = { MediaType.APPLICATION_JSON_VALUE })
@Validated
@Tag(name = "CRUD REST APIs for Cards in Krishna9787", description = "CRUD REST APIs in Krishna9787 to FETCH, CREATE, UPDATE, DELETE card details")
public class CardsController {
        private ICardService iCardService;

        private Logger logger = LoggerFactory.getLogger(CardsController.class);

        public CardsController(ICardService iCardService) {
                this.iCardService = iCardService;
        }

        @Autowired
        private CardsContactInfoDto cardsContactInfoDto;

        @Operation(summary = "Create Card REST API", description = "REST API to create new Card")
        @ApiResponses({
                        @ApiResponse(responseCode = "201", description = "HTTP Status CREATED")
        })
        @PostMapping("/create")
        public ResponseEntity<ResponseDto> createCard(
                        @RequestParam @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile Number should be 10 digit") String mobileNumber) {
                iCardService.createCard(mobileNumber);
                return ResponseEntity
                                .status(HttpStatus.CREATED)
                                .body(new ResponseDto(CardsConstants.STATUS_201, CardsConstants.MESSAGE_201));
        }

        @Operation(summary = "Fetch Card REST API", description = "Fetch Card details using mobile number"

        )
        @ApiResponses({
                        @ApiResponse(responseCode = "200", description = "HTTP STATUS OK")
        })
        @GetMapping("/fetch")
        public ResponseEntity<CardsDto> fetchCard(@RequestHeader("krishna9787-correlation-id") String correlationId,
                        @RequestParam @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile Number should be 10 digit") String mobileNumber) {
                logger.debug("krishna9787-correlation-id found {}", correlationId);
                CardsDto cardsDto = iCardService.fetchCards(mobileNumber);

                return ResponseEntity
                                .status(HttpStatus.OK)
                                .body(cardsDto);
        }

        @Operation(summary = "REST API TO UPDATE CARD", description = "REST API TO UPDATE CARD")
        @ApiResponses({
                        @ApiResponse(responseCode = "201", description = ""

                        ),
                        @ApiResponse(responseCode = "417", description = "Expectation Failed"),
                        @ApiResponse(responseCode = "500", description = "Http Internal Server Error")
        })
        @PutMapping("/update")
        public ResponseEntity<ResponseDto> updateCard(@Valid @RequestBody CardsDto cardsDto) {
                boolean isUpdated = iCardService.updateCard(cardsDto);

                if (isUpdated) {
                        return ResponseEntity
                                        .status(HttpStatus.OK)
                                        .body(new ResponseDto(CardsConstants.STATUS_200, CardsConstants.MESSAGE_200));
                } else {
                        return ResponseEntity
                                        .status(HttpStatus.EXPECTATION_FAILED)
                                        .body(new ResponseDto(CardsConstants.STATUS_417,
                                                        CardsConstants.MESSAGE_417_UPDATE));
                }
        }

        @Operation(summary = "REST API for delete card", description = "Rest API to delete card")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", description = "Http Status Code OK"),
                        @ApiResponse(responseCode = "417", description = "Exception encountered", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))),
                        @ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
        })
        @DeleteMapping("/delete")
        public ResponseEntity<ResponseDto> deleteCard(String mobileNumber) {
                boolean isDeleted = iCardService.deleteCard(mobileNumber);

                if (isDeleted) {
                        return ResponseEntity
                                        .status(HttpStatus.OK)
                                        .body(new ResponseDto(CardsConstants.STATUS_200, CardsConstants.MESSAGE_200));
                } else {
                        return ResponseEntity
                                        .status(HttpStatus.EXPECTATION_FAILED)
                                        .body(new ResponseDto(CardsConstants.STATUS_417,
                                                        CardsConstants.MESSAGE_417_DELETE));
                }
        }

        @Operation(summary = "Rest API to fetch Contact Info", description = "Rest API to fetch Contact Info related to Cards project")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", description = "Http Status OK"),
                        @ApiResponse(responseCode = "500", description = "Internal Server Error")
        })
        @GetMapping("/contact-info")
        public ResponseEntity<CardsContactInfoDto> fecthContactInfo() {
                return ResponseEntity
                                .status(HttpStatus.OK)
                                .body(cardsContactInfoDto);
        }

}
