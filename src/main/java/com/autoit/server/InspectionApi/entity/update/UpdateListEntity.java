package com.autoit.server.InspectionApi.entity.update;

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
@Table(name = "tbl_update_list")
public class UpdateListEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // PK & Autoincriment
    @Column
    private int id;

    @Column
    private int dispOrder;

    @Column
    private String fileName;

    @Column
    private String awsKey;

    @Column
    private String pathSub;

    @Column
    private String hashCode;

    @ManyToOne
    @JoinColumn(name = "update_type_id")
    private UpdateTypeEntity updateTypeId;

    @ManyToOne
    @JoinColumn(name = "update_main_id")
    private UpdateMainEntity updateMainId;

    @Column
    private Timestamp updateTime;

    @Column
    private String note;
}
