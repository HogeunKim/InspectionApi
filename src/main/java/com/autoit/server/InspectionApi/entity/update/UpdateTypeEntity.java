package com.autoit.server.InspectionApi.entity.update;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "tbl_update_type")
@Getter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class UpdateTypeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int id;

    @Column
    private String name;

    @Column
    private String description;

    @Column
    private String tag;
}
