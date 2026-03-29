package com.autoit.server.InspectionApi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.DeviceMainEntity;
import com.autoit.server.InspectionApi.entity.RefImageEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoRefImage extends JpaRepository<RefImageEntity, Integer> {
    public List<RefImageEntity> findByDeviceIdAndCamNum(DeviceMainEntity deviceId, int camNum);
}
