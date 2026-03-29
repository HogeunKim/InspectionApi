package com.autoit.server.InspectionApi.dto;

import java.sql.Timestamp;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Data
@Getter
@Setter
@ToString
public class DeviceInfo {
    private Integer factoryId;

    private String factoryName;

    private Integer projectId;

    private String projectName;

    private Integer hdsRackId;

    private String hdsRackSerialNum;

    private String hdsTitle;

    private Integer modId;

    private String modSerialNum;

    private String modTitle;

    private Integer camId;

    private String camSerialNum;

    private Integer camNum;

    // 250908
    private Integer lineNum;

    private String cpuId;

    private String pcbId;

    private Integer axisX;

    private Integer axisY;

    private Boolean status;

    private Timestamp insertDatetime;

    private Timestamp updateDatetime;

    // private Integer deviceLevel;
}
