package com.autoit.server.InspectionApi.dto;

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
public class DeviceStatusDTO {
    private Integer id;

    private Integer deviceId;

    private Integer isUpload;

    private Integer uploadInterval;

    private Boolean isNetWork;

    private Boolean isAiBackup;

    private Boolean isOtaFw;

    private Boolean isOtaAiModel;
}
