package com.autoit.server.InspectionApi.repository.prod;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autoit.server.InspectionApi.entity.prod.ProdDayEntity;
import com.autoit.server.InspectionApi.entity.prod.ProdMainEntity;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Repository
public interface RepoProdDay extends JpaRepository<ProdDayEntity, Integer> {

    List<RepoProdDay> findByProdMainId(ProdMainEntity entity);

    List<RepoProdDay> findByDate(LocalDate date);

}
