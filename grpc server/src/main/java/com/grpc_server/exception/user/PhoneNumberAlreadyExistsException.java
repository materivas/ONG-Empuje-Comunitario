package com.grpc_server.exception.user;

public class PhoneNumberAlreadyExistsException extends Exception {
    public PhoneNumberAlreadyExistsException(String message) {
        super(message);
    }
}
