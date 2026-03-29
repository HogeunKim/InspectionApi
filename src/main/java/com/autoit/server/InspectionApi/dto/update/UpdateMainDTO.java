package com.autoit.server.InspectionApi.dto.update;

import java.sql.Timestamp;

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
public class UpdateMainDTO {

    private Integer id;

    private String name;

    private String modelName;

    /** tbl_update_custom.id (FK) */
    private Integer customNo;

    private String customName;

    private Timestamp inserTime;

    private Timestamp updateTime;

    private Boolean isDelete;

    private String note;
}