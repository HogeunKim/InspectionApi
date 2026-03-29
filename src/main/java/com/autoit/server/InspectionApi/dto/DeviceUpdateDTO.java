package com.autoit.server.InspectionApi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Data
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class DeviceUpdateDTO {
    private int index;

    private Integer id;

    private String hostName;

    private String cpuId;

    private String pcbId;

    private String serialNumber;

    private String vehicleName;

    private String setId;

    private String titleName;

    private int modelId;
}
