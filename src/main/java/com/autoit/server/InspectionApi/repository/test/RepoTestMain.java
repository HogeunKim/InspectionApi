package com.autoit.server.InspectionApi.repository.test;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.test.TestMainEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoTestMain extends JpaRepository<TestMainEntity, Integer> {
    List<TestMainEntity> findByHostName(String hostName);

}
