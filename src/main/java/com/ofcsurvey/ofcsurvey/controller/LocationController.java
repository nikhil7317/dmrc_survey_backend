package com.ofcsurvey.ofcsurvey.controller;


import com.ofcsurvey.ofcsurvey.DTO.ResponseDTO;
import com.ofcsurvey.ofcsurvey.model.LocationModel;
import com.ofcsurvey.ofcsurvey.service.LocationService;

import java.time.LocalDate;
import java.util.Base64;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class LocationController {

    @Autowired
    private LocationService locationService;

    @PostMapping(
            value = "/addLocationData",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
        )
        public ResponseEntity<ResponseDTO<Void>> addLocationData(
        		 @RequestParam("accuracy") String accuracy,
        	        @RequestParam("latitude") String latitude,
        	        @RequestParam("longitude") String longitude,
        	        @RequestParam("locality") String locality,
        	        @RequestParam("city") String city,
        	        @RequestParam("state") String state,
        	        @RequestParam("country") String country,
        	        @RequestParam("pincode") String pincode,
        	        @RequestParam("district") String district,
        	        @RequestParam("isOffline") boolean isOffline,
        	        @RequestParam("direction") String direction,
        	        @RequestParam("deviceType") String deviceType,
        	        @RequestParam("deviceNo") String deviceNo,
        	        @RequestParam("poleNo") String poleNo,
        	        @RequestParam("poleDistance") String poleDistance,
        	        @RequestParam("oheHeight") String oheHeight,
        	        @RequestParam(value = "img_file", required = false) MultipartFile imgFile
        ) {
            try {
                locationService.saveLocation(
                        accuracy, latitude, longitude, locality, city, state,
                        country, pincode, district, isOffline, direction, deviceType,
                        deviceNo, poleNo, poleDistance, oheHeight, imgFile
                );

                return ResponseEntity.ok(new ResponseDTO<>(null, true, "Location saved successfully"));
            } catch (Exception e) {
                return ResponseEntity.status(500).body(
                        new ResponseDTO<>(null, false, "Failed to save location: " + e.getMessage())
                );
            }
        }

    @GetMapping("/getLocationDataById")
    public ResponseEntity<ResponseDTO<LocationModel>> getLocation(@RequestParam Long id) {
        try {
            LocationModel location = locationService.getLocationById(id);
            if (location == null) {
                return ResponseEntity.status(404).body(
                    new ResponseDTO<>(null, false, "Location not found with id: " + id)
                );
            }
            return ResponseEntity.ok(
                new ResponseDTO<>(location, true, "Location fetched successfully")
            );
        } catch (Exception e) {
            return ResponseEntity.status(500).body(
                new ResponseDTO<>(null, false, "Error fetching location: " + e.getMessage())
            );
        }
    }
    
    @GetMapping("/getLocationData")
    public ResponseEntity<ResponseDTO<Page<LocationModel>>> getLocationData(
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
        @RequestParam(required = false) String searchQuery,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        Page<LocationModel> locationData = locationService.getLocationsData(fromDate, toDate, searchQuery, page, size);
        return ResponseEntity.ok(new ResponseDTO<>(locationData, true, "Location data fetched successfully"));
    }
    

}
