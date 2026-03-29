package com.autoit.server.InspectionApi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.InstallDetailEntity;
import com.autoit.server.InspectionApi.entity.InstallMainEntity;

@Repository
public interface RepoInstallDetail extends JpaRepository<InstallDetailEntity, Integer> {
    InstallDetailEntity findByInstallMainId(InstallMainEntity entity);

    List<InstallDetailEntity> findByInstallMainIdIn(List<InstallMainEntity> list);
}
