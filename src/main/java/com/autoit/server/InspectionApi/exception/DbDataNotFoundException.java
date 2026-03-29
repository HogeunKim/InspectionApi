package com.autoit.server.InspectionApi.exception;

public class DbDataNotFoundException extends Exception {
    // 생성자: 메시지를 전달받아 부모 클래스의 생성자에 전달
    public DbDataNotFoundException(String message) {
        super(message);
    }

    // 생성자: 메시지와 원인 예외를 전달받아 부모 클래스의 생성자에 전달
    public DbDataNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
