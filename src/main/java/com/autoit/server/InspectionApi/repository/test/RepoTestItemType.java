package com.autoit.server.InspectionApi.repository.test;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.test.TestItemTypeEntity;
import com.autoit.server.InspectionApi.entity.test.TestTagEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoTestItemType extends JpaRepository<TestItemTypeEntity, Integer> {

    List<TestItemTypeEntity> findByTestTagId(TestTagEntity entity);

}
