package com.ubaidsample.controller;

import com.ubaidsample.constant.AppConstant;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
//@RequestMapping(AppConstant.REQUEST_MAPPING)
@Tag(name = "ApplicationStatusController", description = "Operations related to Application Status")
public class ApplicationStatusController {

    @Value("${spring.application.name}")
    private String applicationName;

    @Operation(
            summary = "Fetch application status",
            description = "This endpoint retrieves the current status of application")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Resource retrieved successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = String.class),
                            examples = @ExampleObject(value = "\"Up and running\""))),
            @ApiResponse(responseCode = "400", description = "Invalid request"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping(value = {"", "/"})
    public String getApplicationStatus() {
        log.info("ApplicationStatusController -> getApplicationStatus() called");
        return String.format(" %s application is up and running!", applicationName);
    }
}