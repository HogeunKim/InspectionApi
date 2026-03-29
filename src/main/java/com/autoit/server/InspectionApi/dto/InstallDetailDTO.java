package com.autoit.server.InspectionApi.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class InstallDetailDTO {
    private int id;

    private int camNum;

    private int lineNum;

    private int installMainId;
}
