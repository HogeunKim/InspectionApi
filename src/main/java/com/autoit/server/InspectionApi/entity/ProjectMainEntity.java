package com.autoit.server.InspectionApi.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "tbl_project_main")
public class ProjectMainEntity {
    @Id
    @Column
    private int id;

    @Column
    private String name;

    @Column(name = "layout_w")
    private Integer layoutW;

    @Column(name = "layout_h")
    private Integer layoutH;

    @Column
    private String layoutImgPath;

    @Column
    private String layoutImgName;

    @Column
    private String status;

    @Column
    private Timestamp insertTime;

    @Column
    private Timestamp updateTime;

    @Column
    private String note;

    @Column
    private Boolean isDelete;

    @ManyToOne
    @JoinColumn(name = "factory_id")
    private FactoryEntity factoryId;

    @Column
    private String vehicle;

}
