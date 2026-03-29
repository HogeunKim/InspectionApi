package com.autoit.server.InspectionApi.entity.test;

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
@Table(name = "tbl_test_item_type")
@Getter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class TestItemTypeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int id;

    @ManyToOne
    @JoinColumn(name = "test_tag_id")
    private TestTagEntity testTagId;

    @Column
    private int pos;

    @Column
    private String name;

    @Column
    private String labelKo;

    @Column
    private String description;

}
