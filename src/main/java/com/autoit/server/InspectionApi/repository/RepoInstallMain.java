package com.autoit.server.InspectionApi.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.DeviceMainEntity;
import com.autoit.server.InspectionApi.entity.InstallMainEntity;
import com.autoit.server.InspectionApi.entity.ProjectMainEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoInstallMain extends JpaRepository<InstallMainEntity, Integer> {

    public List<InstallMainEntity> findByProjectId(ProjectMainEntity projectId);

    public List<InstallMainEntity> findByDeviceUpperId(int id);

    public InstallMainEntity findByDeviceId(DeviceMainEntity entity);

    public List<InstallMainEntity> findByProjectIdInAndDeviceLevel(List<ProjectMainEntity> list, int deviceLevel);

    public InstallMainEntity findByDeviceIdAndDeviceLevel(DeviceMainEntity entity, int deviceLevel);

    public Optional<InstallMainEntity> findByProjectIdAndDeviceId(ProjectMainEntity projEntity,
            DeviceMainEntity devEntity);

}
