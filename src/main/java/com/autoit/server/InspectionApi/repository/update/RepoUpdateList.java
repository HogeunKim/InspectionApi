package com.autoit.server.InspectionApi.repository.update;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.update.UpdateListEntity;
import com.autoit.server.InspectionApi.entity.update.UpdateMainEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoUpdateList extends JpaRepository<UpdateListEntity, Integer> {

    List<UpdateListEntity> findByUpdateMainId(UpdateMainEntity entity);
}
