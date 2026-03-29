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
public class DefaultDTO {
    private int projectId;

    private String cpuId;

    private String msgType;

    private Long timeStamp;

    private Long reqId;

    private Object data;
}
