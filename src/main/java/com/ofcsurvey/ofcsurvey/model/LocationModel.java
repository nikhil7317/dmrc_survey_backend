package com.ofcsurvey.ofcsurvey.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "location_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LocationModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String accuracy;
    private String latitude;
    private String longitude;
    private String locality;
    private String city;
    private String state;
    private String country;
    private String pincode;
    private String district;
    private boolean isOffline;
    private String direction;
    private String deviceType;
    private String deviceNo;
    private String poleNo;
    private String poleDistance;
    private String oheHeight;

    private String imgFile;
    
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}
