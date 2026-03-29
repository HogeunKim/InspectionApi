package com.autoit.server.InspectionApi.repository.update;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.update.UpdateTypeEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoUpdateType extends JpaRepository<UpdateTypeEntity, Integer> {

    UpdateTypeEntity findByName(String name);

    UpdateTypeEntity findByTag(String tag);

}
