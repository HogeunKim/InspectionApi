package com.autoit.server.InspectionApi.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.DeviceMainEntity;
import com.autoit.server.InspectionApi.entity.ModelEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoDeviceMain extends JpaRepository<DeviceMainEntity, Integer> {
    public Optional<DeviceMainEntity> findBySerialNumber(String serialNum);

    // public DeviceMainEntity findBySerialNumber(String hdsSerialNum);

    public List<DeviceMainEntity> findByModelId(ModelEntity entity);

    public Optional<DeviceMainEntity> findByCpuId(String cpuId);
}
