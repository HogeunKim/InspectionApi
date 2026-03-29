package com.autoit.server.InspectionApi.repository.prod;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.prod.ProdMainEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoProdMain extends JpaRepository<ProdMainEntity, Integer> {
    ProdMainEntity findById(int id);

    ProdMainEntity findByName(String name);

}
