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
@Table(name = "tbl_snapshot")
public class SnapshotEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // PK & Autoincriment
    @Column
    private int id;

    @Column
    private String name;

    @Column
    private String path;

    @Column
    private int camNum;

    @Column
    private String uuid;

    @Column
    private Timestamp insertTime;

    @Column
    private int uploadFlag;

    @Column(name = "check_snapshot")
    private Integer checkSnapshot;

    @ManyToOne
    @JoinColumn(name = "device_id", nullable = false)
    private DeviceMainEntity deviceId;
}
