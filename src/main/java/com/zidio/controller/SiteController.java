package com.zidio.controller;

import com.zidio.constants.ApplicationConstants;
import com.zidio.dto.ApiResponse;
import com.zidio.dto.request.SiteRequest;
import com.zidio.entity.Site;
import com.zidio.service.SiteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/sites")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class SiteController {
    private final SiteService siteService;

    // CREATE SITE
    @Operation(
            summary = "Create a new site",
            description = "Creates a new site and associates it with an existing customer. " + "Requires CREATE_SITE permission.")
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "Site created successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Validation failed",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "403",
                    description = "User does not have CREATE_SITE permission",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Customer not found",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)

                    )
            )
    })
    @PostMapping("/create")
    @PreAuthorize("hasAuthority('CREATE_SITE')")
    public ResponseEntity<ApiResponse<Site>> createSite(@Valid @RequestBody SiteRequest request) {

        Site site = siteService.createSite(request);
        ApiResponse<Site> response = new ApiResponse<>(
                true,
                HttpStatus.CREATED.value(),
                ApplicationConstants.SITE_CREATED,
                site,
                OffsetDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // UPDATE SITE
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('UPDATE_SITE')")
    public ResponseEntity<ApiResponse<Site>> updateSite(@PathVariable Long id, @Valid @RequestBody SiteRequest request) {

        Site site = siteService.updateSite(id, request);
        ApiResponse<Site> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Site updated successfully",
                site,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    // GET SITE BY ID
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('VIEW_SITE')")
    public ResponseEntity<ApiResponse<Site>> getSiteById(@PathVariable Long id) {

        Site site = siteService.getSiteById(id);
        ApiResponse<Site> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Site fetched successfully",
                site,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    // GET ALL SITES
    @GetMapping("/getAllSites")
    @PreAuthorize("hasAuthority('VIEW_SITE')")
    public ResponseEntity<ApiResponse<List<Site>>> getAllSites() {

        List<Site> sites = siteService.getAllSites();
        ApiResponse<List<Site>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Sites fetched successfully",
                sites,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    // GET SITES BY CUSTOMER
    @GetMapping("/customer/{customerId}")
    @PreAuthorize("hasAuthority('VIEW_SITE')")
    public ResponseEntity<ApiResponse<List<Site>>> getSitesByCustomerId(@PathVariable Long customerId) {

        List<Site> sites = siteService.getSitesByCustomerId(customerId);
        ApiResponse<List<Site>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Customer sites fetched successfully",
                sites,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    // DELETE SITE
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('DELETE_SITE')")
    public ResponseEntity<ApiResponse<Site>> deleteSite(@PathVariable Long id) {

        Site site = siteService.deleteSite(id);
        ApiResponse<Site> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Site deleted successfully",
                site,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }
}