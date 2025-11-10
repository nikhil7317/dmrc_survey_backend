package com.ofcsurvey.ofcsurvey.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ofcsurvey.ofcsurvey.model.MasterData;

public interface MasterDataRepository extends JpaRepository<MasterData, Long> {
	List<MasterData> findAllByOrderByNameAsc(); 
}

