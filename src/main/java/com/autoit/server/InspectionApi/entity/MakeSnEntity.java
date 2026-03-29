package com.autoit.server.InspectionApi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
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
@Table(name = "tbl_make_sn")
@IdClass(MakeSnId.class)
public class MakeSnEntity {
    @Id
    @Column(name = "date")
    private String date;

    @Id
    @Column(name = "models")
    private String models;

    @Column(name = "count")
    private Integer count;
}
