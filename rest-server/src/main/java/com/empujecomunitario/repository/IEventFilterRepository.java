package com.empujecomunitario.repository;

import com.empujecomunitario.entity.EventFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IEventFilterRepository extends JpaRepository<EventFilter, Long> {
    List<EventFilter> findByUserId(Long userId);
}