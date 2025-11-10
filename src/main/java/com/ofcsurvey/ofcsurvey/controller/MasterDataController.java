package com.ofcsurvey.ofcsurvey.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ofcsurvey.ofcsurvey.DTO.ResponseDTO;
import com.ofcsurvey.ofcsurvey.model.MasterData;
import com.ofcsurvey.ofcsurvey.service.MasterDataService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MasterDataController {

    @Autowired
    private MasterDataService masterDataService;

    @GetMapping("/getAllMasterData")
    public ResponseEntity<ResponseDTO<List<MasterData>>> getAllMasterData() {
        try {
            List<MasterData> data = masterDataService.getAllMasterData();
            return ResponseEntity.ok(
                new ResponseDTO<>(data, true, "Data fetched successfully")
            );
        } catch (Exception e) {
            return ResponseEntity.status(500).body(
                new ResponseDTO<>(null, false, "Failed to fetch data: " + e.getMessage())
            );
        }
    }
}

