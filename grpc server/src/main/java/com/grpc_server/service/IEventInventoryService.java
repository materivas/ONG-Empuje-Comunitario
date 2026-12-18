package com.grpc_server.service;

import com.grpc_server.entity.EventInventory;

import java.util.List;

public interface IEventInventoryService {
    List<EventInventory> findByEventId(Long eventId);
    List<EventInventory> findByEventIdOrdered(Long eventId);
}
