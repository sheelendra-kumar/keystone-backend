package com.zidio.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "Request payload for creating a site")
public class SiteRequest {

    @NotBlank(message = "Site name is required")
    @Size(max = 150, message = "Site name must not exceed 150 characters")
    @Schema(description = "Name of the site", requiredMode = Schema.RequiredMode.REQUIRED)
    private String siteName;


    @Size(max = 255, message = "Address must not exceed 255 characters")
    @Schema(description = "Site address")
    private String address;


    @Size(max = 100, message = "City must not exceed 100 characters")
    @Schema(description = "Site city")
    private String city;


    @Size(max = 100, message = "State must not exceed 100 characters")
    @Schema(description = "Site state")
    private String state;


    @Size(max = 20, message = "Postal code must not exceed 20 characters")
    @Schema(description = "Site postal code")
    private String postalCode;


    @Size(max = 100, message = "Country must not exceed 100 characters")
    @Schema(description = "Site country")
    private String country;


    @Pattern(regexp = "^[0-9]{10}$", message = "Phone must contain exactly 10 digits")
    @Schema(description = "Site contact phone number")
    private String phone;


    @Schema(description = "ID of the customer who owns this site",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Customer ID is required")
    private Long customerId;
}