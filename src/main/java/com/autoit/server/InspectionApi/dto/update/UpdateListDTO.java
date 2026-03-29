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
public class UpdateListDTO {

    private Integer id;

    private Integer updateMainId;

    private String updateName;

    private String typeTag;

    private String typeName;

    private int listOrder;

    private String listFileName;

    private String listAwsKey;

    private String listPathSub;

    private String listHashCode;

    private Timestamp updateTime;

    private String note;

}