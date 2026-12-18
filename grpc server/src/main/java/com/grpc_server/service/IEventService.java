package com.grpc_server.service;

import com.grpc_server.entity.Event;
import com.grpc_server.entity.User;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface IEventService {
    void removeUserFromUpcomingEvents(User user);
    void markPastEventsAsCompleted();
    void markPastEventsAsCompletedWithDateTime(LocalDateTime dateTime);
    Event findById(Long id);
    Event findByIdJoinParticipants(Long eventId);
    Event findByIdJoinEventInventory(Long eventId);

}
