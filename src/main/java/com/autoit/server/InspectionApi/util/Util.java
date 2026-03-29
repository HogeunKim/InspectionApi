package com.autoit.server.InspectionApi.util;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

import com.autoit.server.InspectionApi.dto.DefaultDTO;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.ToNumberPolicy;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
public class Util {
    public static DefaultDTO createReqDefaultDTO(int projectId, String cpuId, String msgType, Long timeStamp,
            Object data, Class<?> objectType) {
        DefaultDTO createDTO = new DefaultDTO();
        createDTO.setProjectId(projectId);
        createDTO.setCpuId(cpuId);
        createDTO.setMsgType(msgType);
        createDTO.setTimeStamp(timeStamp);

        createDTO.setData(objectType.cast(data)); // data가 올바른 타입일 경우 설정

        return createDTO;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    public static Gson getGson() {
        Gson gson = new GsonBuilder()
                .disableHtmlEscaping()
                .setPrettyPrinting()
                .setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE)
                // .serializeNulls()
                .create();

        return gson;
    }

    public static String getLocalDateString(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setTimeZone(TimeZone.getTimeZone("Asia/Seoul"));
        String timeString = sdf.format(date);
        return timeString;
    }

    public static java.sql.Date getDateFromLocalDateString(String dateString) {
        if (dateString == null || dateString.isBlank()) {
            return null;
        }

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.setTimeZone(TimeZone.getTimeZone("Asia/Seoul"));

            // 1. 먼저 java.util.Date로 파싱합니다.
            java.util.Date utilDate = sdf.parse(dateString);

            // 2. 파싱된 utilDate를 java.sql.Date로 변환하여 반환합니다.
            return new java.sql.Date(utilDate.getTime());
        } catch (Exception e) {
            return null;
        }
    }

}
