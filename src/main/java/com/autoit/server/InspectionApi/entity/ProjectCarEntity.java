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
@Table(name = "tbl_project_car")
@Getter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ProjectCarEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int id;

    @JoinColumn(name = "project_id")
    @ManyToOne
    private ProjectMainEntity projectId;

    @JoinColumn(name = "car_type_id")
    @ManyToOne
    private CarTypeEntity carTypeId;

    @Column(name = "is_delete")
    private boolean isDelete;

}
