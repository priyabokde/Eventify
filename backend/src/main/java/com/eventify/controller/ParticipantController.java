package com.eventify.controller;

import com.eventify.model.Participant;
import com.eventify.repository.ParticipantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/participants")
public class ParticipantController {

    @Autowired
    private ParticipantRepository participantRepository;

    @GetMapping
    public List<Participant> getAllParticipants() {
        return participantRepository.findAll();
    }

    @PostMapping
    public Participant registerParticipant(@RequestBody Participant participant) {
        return participantRepository.save(participant);
    }
}
