package com.autoit.server.InspectionApi.dto.test;

import java.sql.Timestamp;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Data
@Getter
@Setter
@ToString
public class DeviceR3kDTO {

    private Integer id;

    private String hostName;

    private String serialNo;

    private String vehicleName;

    private String serialDate;

    private Integer customNo;

    private Timestamp insertDatetime;

    private Timestamp updateDatetime;

    private String modelName;

    private Integer testMainId;

    private Boolean isDelete;

    private String note;

    // private Integer deviceLevel;
}
