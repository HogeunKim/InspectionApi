package com.autoit.server.InspectionApi.dto;

import java.util.List;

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
public class ReqModDTO {
    // web page -> 제어에서 사용하는 중.
    private int index;

    private List<String> listProject;

    private List<String> listHdsSerialNum;

    private List<String> listCpuId;

    private List<String> listPcbId;

    private List<String> listModSerailNum;
}
