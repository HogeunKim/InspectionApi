
package com.autoit.server.InspectionApi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.FactoryEntity;
import com.autoit.server.InspectionApi.entity.ProjectMainEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoProjectMain extends JpaRepository<ProjectMainEntity, Integer> {
    ProjectMainEntity findById(ProjectMainEntity entity);

    List<ProjectMainEntity> findByIdIn(List<Integer> list);

    List<ProjectMainEntity> findByFactoryId(FactoryEntity id);

    List<ProjectMainEntity> findByFactoryIdIn(List<FactoryEntity> list);

}
