package com.autoit.server.InspectionApi.entity.test;

import java.sql.Timestamp;

import com.autoit.server.InspectionApi.entity.ModelEntity;
import com.autoit.server.InspectionApi.entity.prod.ProdDayEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Entity
@Getter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tbl_test_main")
public class TestMainEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // PK & Autoincriment
    @Column
    private int id;

    @Column
    private String hostName;

    @ManyToOne
    @JoinColumn(name = "model_id")
    private ModelEntity modelId;

    @ManyToOne
    @JoinColumn(name = "test_pos_id")
    private TestPosEntity testPosId;

    @ManyToOne
    @JoinColumn(name = "prod_day_id")
    private ProdDayEntity prodDayId;

    @Column
    private Boolean isPassed;

    @Column
    private Boolean isFailed;

    @Column
    private Timestamp insertTime;

    @Column
    private Timestamp updateTime;

    @Column
    private Timestamp timeStart;

    @Column
    private Integer processMs;

    @Column
    private Boolean isDelete;
}
