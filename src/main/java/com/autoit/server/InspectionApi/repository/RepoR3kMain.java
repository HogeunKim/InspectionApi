package com.autoit.server.InspectionApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.R3kMainEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoR3kMain extends JpaRepository<R3kMainEntity, Integer> {
    R3kMainEntity findById(int id);

    R3kMainEntity findByHostName(String hostName);

    R3kMainEntity findBySerialNo(String serialNo);

    R3kMainEntity findByHostNameAndSerialNo(String hostName, String serialNo);
}
