package com.autoit.server.InspectionApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.DeviceMainEntity;
import com.autoit.server.InspectionApi.entity.DeviceStatusEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoDeviceStatus extends JpaRepository<DeviceStatusEntity, Integer> {
    DeviceStatusEntity findByDeviceId(DeviceMainEntity entity);
}
