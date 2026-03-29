package com.autoit.server.InspectionApi.entity;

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
@Table(name = "tbl_device_main")
public class DeviceMainEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // PK & Autoincriment
    @Column
    private int id;

    @Column
    private String hostName;

    @Column
    private String cpuId;

    @Column
    private String pcbId;

    @Column
    private String serialNumber;

    @Column
    private String titleName;

    @Column
    private String vehicleName;

    @Column
    private String setId;

    // TODO : tbl_bom이랑 외래키 연결 필요.
    @Column
    private Integer bomId;

    @Column
    private Boolean isDelete;

    @ManyToOne
    @JoinColumn(name = "model_id")
    private ModelEntity modelId;
}
