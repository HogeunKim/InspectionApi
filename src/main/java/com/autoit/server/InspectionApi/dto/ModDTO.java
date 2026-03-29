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
public class ModDTO {
    // Web -> QR 페이지에서 사용.
    private Integer id;

    private String modSerialNum;

    private String modTitle;

    private List<CamDTO> listCamInfo;
}
