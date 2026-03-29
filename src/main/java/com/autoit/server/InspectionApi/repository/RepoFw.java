package com.autoit.server.InspectionApi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.FwEntity;
import com.autoit.server.InspectionApi.entity.ModelEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoFw extends JpaRepository<FwEntity, Integer> {
    List<FwEntity> findByModelId(ModelEntity modelEntity);
}
