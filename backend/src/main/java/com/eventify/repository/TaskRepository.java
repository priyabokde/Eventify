package com.eventify.repository;

import com.eventify.model.EventTask;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<EventTask, Long> {
}
