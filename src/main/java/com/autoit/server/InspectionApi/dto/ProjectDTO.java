package com.autoit.server.InspectionApi.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Data
@Getter
@Setter
@ToString
public class ProjectDTO {
    private int index;

    private Integer id;

    private String name;

    private String vehicle;

    private String note;

    private Integer factoryId;
}
