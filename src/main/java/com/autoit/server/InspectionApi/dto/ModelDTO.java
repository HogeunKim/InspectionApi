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
public class ModelDTO {
    private int id;

    private String modelName;

    private String modelTag;

    private String modelTypeName;
}
