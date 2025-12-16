package com.wastemanagement.repository;

import com.wastemanagement.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {
    
    // Find location by exact coordinates
    Optional<Location> findByLatitudeAndLongitude(Double latitude, Double longitude);
    
    // Find locations by county
    List<Location> findByCounty(String county);
    
    // Find locations by ward
    List<Location> findByWard(String ward);
    
    // Find locations by county and ward
    List<Location> findByCountyAndWard(String county, String ward);
    
    // Find location by address
    Optional<Location> findByAddress(String address);
    
    // Check if location exists with coordinates
    boolean existsByLatitudeAndLongitude(Double latitude, Double longitude);
    
    // Find locations within a bounding box (for map view)
    @Query("SELECT l FROM Location l WHERE " +
           "l.latitude BETWEEN :minLat AND :maxLat AND " +
           "l.longitude BETWEEN :minLng AND :maxLng")
    List<Location> findLocationsInBoundingBox(
        @Param("minLat") Double minLatitude,
        @Param("maxLat") Double maxLatitude,
        @Param("minLng") Double minLongitude,
        @Param("maxLng") Double maxLongitude
    );
    
    // Count locations by county
    Long countByCounty(String county);
}
