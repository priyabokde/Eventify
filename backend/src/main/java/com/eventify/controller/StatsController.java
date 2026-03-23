package com.eventify.controller;

import com.eventify.repository.EventRepository;
import com.eventify.repository.ParticipantRepository;
import com.eventify.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private ParticipantRepository participantRepository;

    @Autowired
    private TaskRepository taskRepository;

    @GetMapping
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        
        long totalEvents = eventRepository.count();
        long activeParticipants = participantRepository.count();
        
        // Simple mock for tasks completed percentage
        long totalTasks = taskRepository.count();
        long completedTasks = taskRepository.findAll().stream()
                .filter(t -> "Done".equalsIgnoreCase(t.getStatus()))
                .count();
        
        int tasksCompletedPercentage = totalTasks == 0 ? 0 : (int) ((completedTasks * 100) / totalTasks);
        
        stats.put("totalEvents", totalEvents);
        stats.put("activeParticipants", activeParticipants);
        stats.put("tasksCompletedPercentage", tasksCompletedPercentage);
        
        return stats;
    }
}
