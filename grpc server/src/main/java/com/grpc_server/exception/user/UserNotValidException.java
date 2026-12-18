package com.grpc_server.exception.user;

public class UserNotValidException extends Exception {
    public UserNotValidException(String message) {
        super(message);
    }
}
