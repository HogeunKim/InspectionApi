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
@Table(name = "tbl_ai_model")
@Getter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class AiModelEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int id;

    @Column
    private String name;

    @Column
    private String path;

    @Column
    private String version;

    @Column(name = "is_release")
    private boolean isRelease;

    @Column(name = "release_mgr_id")
    private String releaseMgrId;

    @Column(name = "doc_path")
    private String docPath;

    @Column(name = "doc_name")
    private String docName;

    @Column(name = "is_upload")
    private boolean isUpload;

    @Column(name = "release_dt")
    private Timestamp releaseDt;

    @Column(name = "upload_mgr_id")
    private String uploadMgrId;

    @Column(name = "upload_dt")
    private Timestamp uploadDt;

    @Column(name = "release_note")
    private String releaseNote;

    @JoinColumn(name = "project_car_id")
    @ManyToOne
    private ProjectCarEntity projectCarId;
}
