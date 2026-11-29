package com.uinjkt.uas.meetingextractor.controller;

import com.uinjkt.uas.meetingextractor.entity.Meeting;
import com.uinjkt.uas.meetingextractor.repository.MeetingRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/meetings")
public class MeetingHistoryController {

    private final MeetingRepository repo;

    public MeetingHistoryController(MeetingRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Meeting> all() {
        return repo.findAllByOrderByCreatedAtDesc();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Meeting> one(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}