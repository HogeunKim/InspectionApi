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
public class CamDTO {
    private String camSerialNum;

    private Integer camNum;

    private Integer lienNum;
}