package com.autoit.server.InspectionApi.data;

public enum ServerUrl {
    // 서버 URL 상수 정의
    AWS_API_URL("http://localhost:9000"),
    MQTT_CLIENT_URL("http://localhost:9100"),
    STATUS_API_URL("http://localhost:9200"),
    WEB_API_URL("http://localhost:8080");

    private final String url;

    ServerUrl(String url) {
        this.url = url;
    }

    public String getUrl() {
        return url;
    }
}
