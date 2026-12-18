package com.grpc_server.service;

import com.grpc_server.entity.User;

public interface IMailSenderService {
    void send(User user, String password);
}
