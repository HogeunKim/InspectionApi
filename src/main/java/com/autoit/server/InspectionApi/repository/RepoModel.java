package com.autoit.server.InspectionApi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.ModelEntity;
import com.autoit.server.InspectionApi.entity.ModelTypeEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoModel extends JpaRepository<ModelEntity, Integer> {
    public List<ModelEntity> findByModelTypeId(ModelTypeEntity entity);

    public List<ModelEntity> findAllByModelTypeId(ModelTypeEntity entity);

    public ModelEntity findByName(String name);

    @Query("select m from ModelEntity m where m.model_tag = ?1")
    public ModelEntity findByModelTag(String modelTag);

}
