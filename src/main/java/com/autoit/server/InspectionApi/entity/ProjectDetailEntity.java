package com.autoit.server.InspectionApi.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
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
@Table(name = "tbl_project_detail")
public class ProjectDetailEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // PK & Autoincriment
    @Column
    private int id;

    @Column
    private String layoutImgPath;

    @Column
    private String layoutImgName;

    @Column
    private Integer layoutWidth;

    @Column
    private Integer layoutHeight;

    @Column
    private int status;

    @Column
    private Timestamp insertTime;

    @Column
    private Timestamp updateTime;

    @OneToOne
    @JoinColumn(name = "projectId")
    private ProjectMainEntity projectId;
}
