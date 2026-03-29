package com.autoit.server.InspectionApi.repository.test;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.test.DeviceR3kEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoDeviceR3K extends JpaRepository<DeviceR3kEntity, Integer> {
    DeviceR3kEntity findById(int id);

    DeviceR3kEntity findByHostName(String hostName);

    DeviceR3kEntity findBySerialNo(String serialNo);

    DeviceR3kEntity findByHostNameAndSerialNo(String hostName, String serialNo);

}
