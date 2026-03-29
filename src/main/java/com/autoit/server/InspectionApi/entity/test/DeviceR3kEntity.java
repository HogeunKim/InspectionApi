package com.autoit.server.InspectionApi.entity.test;

import java.sql.Timestamp;

import com.autoit.server.InspectionApi.entity.ModelEntity;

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
public class DeviceR3kEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int id;

    @Column
    private String hostName;

    @Column
    private String serialNo;

    @Column
    private String vehicleName;

    @Column
    private String serialDate;

    @Column
    private int customNo;

    @Column
    private int bomId;

    @Column
    private Timestamp insertTime;

    @Column
    private Timestamp updateTime;

    @ManyToOne
    @JoinColumn(name = "model_id")
    private ModelEntity modelId;

    @ManyToOne
    @JoinColumn(name = "test_main_id")
    private TestMainEntity testMainId;

    @Column
    private Boolean isDelete;

    @Column
    private String note;

}
