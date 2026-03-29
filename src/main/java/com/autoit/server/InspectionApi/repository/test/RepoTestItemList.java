package com.autoit.server.InspectionApi.repository.test;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.test.TestItemListEntity;
import com.autoit.server.InspectionApi.entity.test.TestMainEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoTestItemList extends JpaRepository<TestItemListEntity, Integer> {

    List<TestItemListEntity> findByTestMainId(TestMainEntity entity);

}
