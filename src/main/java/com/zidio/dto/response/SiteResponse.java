package com.zidio.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SiteResponse {

    private Long id;

    private String siteName;

    private String address;

    private String city;

    private String state;

    private String postalCode;

    private String country;

    private String phone;
}