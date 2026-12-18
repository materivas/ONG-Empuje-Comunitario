package com.grpc_server.mapper;

import com.grpc_server.entity.Event;
import com.grpc_server.entity.EventInventory;
import com.grpc_server.service.EventServiceClass;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

public class EventInventoryMapper {

    public EventServiceClass.DonationDto toDonationDto(EventInventory eventInventory){
        return EventServiceClass.DonationDto.newBuilder()
                .setUsername(eventInventory.getUser().getUsername())
                .setDescription(eventInventory.getInventory().getDescription())
                .setQuantity(eventInventory.getQuantityDistributed())
                .setDistributionDate(toTimestamp(eventInventory.getDistributionDate()))
                .build();
    }

    // convierte localdatetime a timestamp
    public com.google.protobuf.Timestamp toTimestamp(LocalDateTime t){
        Instant instant = t.toInstant(ZoneOffset.UTC);

        return com.google.protobuf.Timestamp.newBuilder()
                .setSeconds(instant.getEpochSecond())
                .setNanos(instant.getNano())
                .build();
    }
}
