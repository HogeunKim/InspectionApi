package com.autoit.server.InspectionApi.dto;

// TODO : projectId를 String -> Int 변경 시, 삭제.
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Data
@Getter
@Setter
@ToString
public class TmpDTO {
    private String projectId;

    private String cpuId;

    private String msgType;

    private int timeStamp;

    private Object data;
}
