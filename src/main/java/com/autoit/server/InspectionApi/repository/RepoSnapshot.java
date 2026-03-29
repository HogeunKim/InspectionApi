package com.autoit.server.InspectionApi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.DeviceMainEntity;
import com.autoit.server.InspectionApi.entity.SnapshotEntity;

@Repository
public interface RepoSnapshot extends JpaRepository<SnapshotEntity, Integer> {
    List<SnapshotEntity> findByDeviceId(DeviceMainEntity deviceId);

    SnapshotEntity findByNameAndPath(String path, String name);
}