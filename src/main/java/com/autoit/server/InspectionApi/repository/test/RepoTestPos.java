package com.autoit.server.InspectionApi.repository.test;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.test.TestPosEntity;
import com.autoit.server.InspectionApi.entity.test.TestTagEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoTestPos extends JpaRepository<TestPosEntity, Integer> {
    List<TestPosEntity> findByName(String posName);

    List<TestPosEntity> findByTestTagId(TestTagEntity entity);

}
