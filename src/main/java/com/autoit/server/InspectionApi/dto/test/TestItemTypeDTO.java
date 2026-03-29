package com.autoit.server.InspectionApi.dto.test;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Data
@Getter
@Setter
@ToString
public class TestItemTypeDTO {

    private Integer id;

    private String testTag;

    private Integer posId;

    private String typeName;

    private String typeLabelKo;

    private String description;
}
