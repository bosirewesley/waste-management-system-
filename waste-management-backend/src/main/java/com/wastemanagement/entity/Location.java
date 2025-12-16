// java
package com.wastemanagement.entity;

import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name = "locations")
public class Location {

    // Getters and setters
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double latitude;
    private Double longitude;

    @Column(columnDefinition = "TEXT")
    private String address;

    private String county;
    private String ward;

    public Location() {}

    public void setId(Long id) { this.id = id; }

    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public void setAddress(String address) { this.address = address; }

    public void setCounty(String county) { this.county = county; }

    public void setWard(String ward) { this.ward = ward; }
}
