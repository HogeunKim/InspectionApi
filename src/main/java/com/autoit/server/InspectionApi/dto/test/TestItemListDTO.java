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
public class TestItemListDTO {

    private Integer id;

    private Integer testMainId;

    private String hostName;

    private Integer itemTypeId;

    private Integer itemTypePos;

    private String itemTypeName;

    private Boolean isPassed;

    private Integer processMs;

    private Timestamp inserTime;

    private Timestamp updateTime;

    private String description;

}
