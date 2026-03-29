package com.autoit.server.InspectionApi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.FactoryEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoFactory extends JpaRepository<FactoryEntity, Integer> {
    List<FactoryEntity> findByIdIn(List<Integer> ids);

    FactoryEntity findByName(String name);
}
