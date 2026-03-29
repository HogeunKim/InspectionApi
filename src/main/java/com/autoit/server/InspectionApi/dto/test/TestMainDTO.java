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
public class TestMainDTO {

    private Integer id;

    private String hostName;

    private String modelName;

    private Integer testPosId;

    private String testPosName;

    private Integer prodDayId;

    private Boolean isPassed;

    private Boolean isFailed;

    private Timestamp inserTime;

    private Timestamp updateTime;

    private Timestamp testStartTime;

    private Integer processMs;

    private Boolean isDelete;

}
