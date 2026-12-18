package com.grpc_server.factory;

import com.grpc_server.service.UtilsServiceClass;

public class ResponseFactory {
    public static UtilsServiceClass.Response createResponse(String message, boolean succeeded) {
        return UtilsServiceClass.Response
                .newBuilder()
                .setMessage(message)
                .setSucceeded(succeeded)
                .build();
    }
}
