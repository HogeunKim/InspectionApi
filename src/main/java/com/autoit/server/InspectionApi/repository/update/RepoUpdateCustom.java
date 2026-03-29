package com.autoit.server.InspectionApi.repository.update;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.update.UpdateCustomEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoUpdateCustom extends JpaRepository<UpdateCustomEntity, Integer> {
    UpdateCustomEntity findById(int id);

    UpdateCustomEntity findByCustomNo(Integer customNo);
}
