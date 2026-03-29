package com.autoit.server.InspectionApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.AgencyEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoAgency extends JpaRepository<AgencyEntity, Integer> {
    AgencyEntity findById(int id);
}
