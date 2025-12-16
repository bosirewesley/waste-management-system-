package com.wastemanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportDTO {

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Image URL is required")
    private String imageUrl;

    // Location data
    @NotNull(message = "Latitude is required")
    private Double latitude;

    @NotNull(message = "Longitude is required")
    private Double longitude;

    private String address;

    // User data
    @NotBlank(message = "User name is required")
    private String userName;

    @NotBlank(message = "User email is required")
    private String userEmail;

    private String userPhone;

    // Optional: Kenyan context
    private String county; // e.g., "Nairobi", "Mombasa"
    private String ward;   // specific area/ward
}
