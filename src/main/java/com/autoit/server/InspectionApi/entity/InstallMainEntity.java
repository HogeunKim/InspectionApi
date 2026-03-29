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
@Table(name = "tbl_install_main")
public class InstallMainEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // PK & Autoincriment
    @Column
    private int id;

    @Column
    private Integer deviceUpperId;

    @Column
    private Integer x;

    @Column
    private Integer y;

    @Column(name = "scale_x")
    private Double scaleX;

    @Column(name = "scale_y")
    private Double scaleY;

    @Column
    private Boolean status;

    @Column
    private Timestamp insertDatetime;

    @Column
    private Timestamp updateDatetime;

    @Column
    private int deviceLevel;

    @Column
    private Boolean isDelete;

    @ManyToOne
    @JoinColumn(name = "project_id", nullable = false)
    private ProjectMainEntity projectId;

    @ManyToOne
    @JoinColumn(name = "device_id", nullable = false)
    private DeviceMainEntity deviceId;
}