package com.autoit.server.InspectionApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.MakeSnEntity;
import com.autoit.server.InspectionApi.entity.MakeSnId;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoMakeSn extends JpaRepository<MakeSnEntity, MakeSnId> {
    MakeSnEntity findByDateAndModels(String date, String models);
}
