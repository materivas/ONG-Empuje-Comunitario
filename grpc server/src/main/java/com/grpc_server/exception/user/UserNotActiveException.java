package com.grpc_server.exception.user;

public class UserNotActiveException extends Exception {
    public UserNotActiveException(String message) {
        super(message);
    }
}
