package com.autoit.server.InspectionApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.VehicleTypeEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoVehicleType extends JpaRepository<VehicleTypeEntity, Integer> {

    VehicleTypeEntity findByName(String name);

    VehicleTypeEntity findByTag(String tag);

}
