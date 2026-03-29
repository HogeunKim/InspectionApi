package com.autoit.server.InspectionApi.dto.update;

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
public class UpdateTypeDTO {

    private Integer id;

    private String typeName;

    private String desc;

    private String typeTag;
}