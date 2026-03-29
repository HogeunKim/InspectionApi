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
public class ProdMainDTO {

    private Integer id;

    private String productionName;

    private Boolean isFinished;

    private String targetDate;

    private String startDate;

    private String currentDate;

    private Integer totTargetQty;

    private Integer totTestedQty;

    private Integer totPassQty;

    private Integer totFailQty;

    private String modelName;

    private Boolean isDelete;

    private String note;

}