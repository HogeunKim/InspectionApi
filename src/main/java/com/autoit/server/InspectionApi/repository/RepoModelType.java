package com.autoit.server.InspectionApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.ModelTypeEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoModelType extends JpaRepository<ModelTypeEntity, Integer> {
    ModelTypeEntity findByType(String type);
}
