package com.ofcsurvey.ofcsurvey.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ofcsurvey.ofcsurvey.model.MasterData;
import com.ofcsurvey.ofcsurvey.repository.MasterDataRepository;

import java.util.Comparator;
import java.util.List;

@Service
public class MasterDataService {

    @Autowired
    private MasterDataRepository masterDataRepository;

    public List<MasterData> getAllMasterData() {
        List<MasterData> data = masterDataRepository.findAll();
        data.sort(Comparator.comparing(MasterData::getName));
        return data;
    }
}

