package com.autoit.server.InspectionApi.dto.prod;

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
public class ProdDayDTO {

    private Integer id;

    private String productionName;

    private String productionDate;

    private Integer totTargetQty;

    private Integer totTestedQty;

    private Integer totPassQty;

    private Integer totFailQty;

    private Integer dayTargetQty;

    private Integer dayTestedQty;

    private Integer dayPassQty;

    private Integer dayFailQty;

    private String modelName;

    private Boolean isDelete;

}