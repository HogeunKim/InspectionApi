package com.autoit.server.InspectionApi.dto;

import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Data
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class InstallUpdateDTO {
    private Integer index;

    private Integer id;

    private Integer deviceUpperId;

    private Integer x;

    private Integer y;

    private Double scaleX;

    private Double scaleY;

    private Boolean status;

    private Timestamp insertDatetime;

    private Timestamp updateDatetime;

    private int deviceLevel;

    private int projectId;

    private int deviceId;

    private Boolean isDelete;

}
