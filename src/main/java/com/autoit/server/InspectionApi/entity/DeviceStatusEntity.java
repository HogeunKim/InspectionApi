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
@Table(name = "tbl_device_status")
public class DeviceStatusEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int id;

    @Column
    private int isUpload;

    @Column
    private int uploadInterval;

    @Column
    private boolean isNetwork;

    @Column
    private boolean isAiBackup;

    @Column
    private boolean isOtaFw;

    @Column
    private boolean isOtaAiModel;

    @Column
    private Timestamp lastHeartbeatDatetime;

    @Column
    private boolean isConnect;

    @Column(name = "check_snapshot_1")
    private Integer checkSnapshot1;

    @Column(name = "check_snapshot_2")
    private Integer checkSnapshot2;

    @Column
    private Integer isBurstMode;

    @Column
    private Long fwDownProgress;

    @Column
    private String fwUpdateVersion;

    @Column
    private Integer burstSec;

    @Column(name = "live_cam_1")
    private Boolean liveCam1;

    @Column(name = "live_cam_2")
    private Boolean liveCam2;

    @Column
    private Boolean isBypass;

    @Column
    private String configSession;

    @Column
    private String otaSession;

    @OneToOne
    @JoinColumn(name = "device_id")
    private DeviceMainEntity deviceId;
}
