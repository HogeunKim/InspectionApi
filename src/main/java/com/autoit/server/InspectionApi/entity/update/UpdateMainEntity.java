package com.autoit.server.InspectionApi.entity.update;

import java.sql.Timestamp;

import com.autoit.server.InspectionApi.entity.ModelEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
@Table(name = "tbl_update_main")
public class UpdateMainEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // PK & Autoincriment
    @Column(name = "id")
    private Integer id;

    @Column(name = "name", length = 255, nullable = true)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "model_id", nullable = false)
    private ModelEntity modelId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "custom_id", nullable = false)
    private UpdateCustomEntity customId;

    @Column(name = "insert_time", nullable = true)
    private Timestamp insertTime;

    @Column(name = "update_time", nullable = true)
    private Timestamp updateTime;

    @Column(name = "is_delete", nullable = false)
    private Boolean isDelete;

    @Column(name = "note", length = 255, nullable = true)
    private String note;
}
