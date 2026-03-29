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
public class UpdateCustomDTO {

    private Integer id;

    private Integer customNo;

    private String name;

    private String specUi;

    private String description;

    private Boolean isDisable;
}
