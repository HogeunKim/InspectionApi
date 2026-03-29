package com.autoit.server.InspectionApi.dto;

import java.sql.Timestamp;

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
public class FwDTO {
    // ----------------------------------------------------------------------------------------------
    // FwUpdate protocol.
    private String fwVersion;

    private String fwUrl;

    private int fwSize;

    // ----------------------------------------------------------------------------------------------
    // DB Fw Data.
    private int id;

    private String name;

    private String path;

    private boolean uploadFlag;

    private String version;

    private Timestamp updateDate;

    private int fileSize;

    private int modelId;

}
