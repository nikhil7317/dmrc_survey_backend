package com.ofcsurvey.ofcsurvey.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.ofcsurvey.ofcsurvey.model.LocationModel;

@Repository
public interface LocationRepository extends JpaRepository<LocationModel, Long>, JpaSpecificationExecutor<LocationModel> {
}
