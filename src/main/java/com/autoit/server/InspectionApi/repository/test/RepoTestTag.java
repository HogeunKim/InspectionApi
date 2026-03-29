package com.autoit.server.InspectionApi.repository.test;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.test.TestTagEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoTestTag extends JpaRepository<TestTagEntity, Integer> {
    TestTagEntity findByName(String tagName);

}
