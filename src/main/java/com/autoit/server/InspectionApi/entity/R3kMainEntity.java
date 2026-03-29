package com.autoit.server.InspectionApi.entity;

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
@Table(name = "tbl_r3k_main")
public class R3kMainEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // PK & Autoincriment
    @Column
    private int id;

    @Column
    private String hostName;

    @Column
    private String serialNo;

    @Column
    private String vehicleName;

    @Column
    private Integer customNo;

    // TODO : tbl_bom이랑 외래키 연결 필요.
    @Column
    private Integer bomId;

    @Column
    private Timestamp insertTime;

    @Column
    private Timestamp updateTime;

    @ManyToOne
    @JoinColumn(name = "model_id")
    private ModelEntity modelId;

    @Column
    private Boolean isDelete;

    @Column
    private String note;
}
