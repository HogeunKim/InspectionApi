package com.autoit.server.InspectionApi.entity;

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
@Table(name = "tbl_device_detail")
public class DeviceDetailEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int id;

    // @JoinColumn(name = "fw_id")
    // private FwEntity fwId;

    @Column
    private Integer fwId;

    @Column
    private String lanIp;

    @Column
    private String fwVersion;

    @Column
    private String aiModelVersion;

    @Column
    private String wifiSsid;

    @Column
    private String wifiStatus;

    @Column
    private String brokerAddr;

    @Column
    private Integer brokerPort;

    @Column
    private Integer tpuCount;

    @OneToOne
    @JoinColumn(name = "device_id")
    private DeviceMainEntity deviceId;
}
