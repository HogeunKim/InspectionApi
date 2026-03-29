package com.autoit.server.InspectionApi.repository.update;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.update.UpdateMainEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoUpdateMain extends JpaRepository<UpdateMainEntity, Integer> {
    UpdateMainEntity findById(int id);

    UpdateMainEntity findByName(String name);

}
