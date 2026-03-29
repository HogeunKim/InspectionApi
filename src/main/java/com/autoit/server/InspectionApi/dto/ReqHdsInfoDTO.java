package com.autoit.server.InspectionApi.dto;

import java.util.List;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Data
@Getter
@Builder
@Setter
@ToString
public class ReqHdsInfoDTO {
    private int id;

    private Integer factoryId;

    private String factoryName;

    private int projectId;

    private String projectName;

    private String hdsSerialNum;

    private List<ModDTO> listModInfo;

}