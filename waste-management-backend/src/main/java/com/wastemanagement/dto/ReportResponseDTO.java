// java
package com.wastemanagement.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;

import java.time.LocalDateTime;

public class ReportResponseDTO {

    private Long id;
    private String title;
    private String description;
    private String imageUrl;
    private String status;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime updatedAt;

    private LocationDTO location;
    private UserDTO user;

    public ReportResponseDTO() {}

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public LocationDTO getLocation() { return location; }
    public void setLocation(LocationDTO location) { this.location = location; }

    public UserDTO getUser() { return user; }
    public void setUser(UserDTO user) { this.user = user; }

    // Nested DTOs
    @Getter
    public static class LocationDTO {
        // Getters and setters
        private Long id;
        private Double latitude;
        private Double longitude;
        private String address;
        private String county;
        private String ward;

        public LocationDTO() {}

        public LocationDTO(Long id, Double latitude, Double longitude, String address, String county, String ward) {
            this.id = id; this.latitude = latitude; this.longitude = longitude;
            this.address = address; this.county = county; this.ward = ward;
        }

        public void setId(Long id) { this.id = id; }

        public void setLatitude(Double latitude) { this.latitude = latitude; }

        public void setLongitude(Double longitude) { this.longitude = longitude; }

        public void setAddress(String address) { this.address = address; }

        public void setCounty(String county) { this.county = county; }

        public void setWard(String ward) { this.ward = ward; }
    }

    @Getter
    public static class UserDTO {
        // Getters and setters
        private Long id;
        private String name;
        private String email;
        private String phoneNumber;

        public UserDTO() {}

        public UserDTO(Long id, String name, String email, String phoneNumber) {
            this.id = id; this.name = name; this.email = email; this.phoneNumber = phoneNumber;
        }

        public void setId(Long id) { this.id = id; }

        public void setName(String name) { this.name = name; }

        public void setEmail(String email) { this.email = email; }

        public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    }
}
