package com.autoit.server.InspectionApi.entity.test;

import java.sql.Timestamp;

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
@Table(name = "tbl_test_item_list")
public class TestItemListEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // PK & Autoincriment
    @Column
    private int id;

    @ManyToOne
    @JoinColumn(name = "test_main_id")
    private TestMainEntity testMainId;

    @ManyToOne
    @JoinColumn(name = "test_item_type_id")
    private TestItemTypeEntity testItemTypeId;

    @Column
    private Boolean isPassed;

    @Column
    private Integer processMs;

    @Column
    private Timestamp insertTime;

    @Column
    private Timestamp updateTime;

    @Column
    private String description;

}
