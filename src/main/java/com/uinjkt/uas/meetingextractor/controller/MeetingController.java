package com.uinjkt.uas.meetingextractor.controller;

import com.uinjkt.uas.meetingextractor.dto.MeetingRequest;
import com.uinjkt.uas.meetingextractor.dto.MeetingSummaryResponse;
import com.uinjkt.uas.meetingextractor.service.MeetingAiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/meetings")
@CrossOrigin(origins = "*") // Supaya frontend HTML/JS temanmu bisa langsung hit API tanpa kena CORS
public class MeetingController {

    private final MeetingAiService meetingAiService;

    public MeetingController(MeetingAiService meetingAiService) {
        this.meetingAiService = meetingAiService;
    }

    @PostMapping("/extract")
    public ResponseEntity<MeetingSummaryResponse> extractNotes(@RequestBody MeetingRequest request) {
        if (request.rawNotes() == null || request.rawNotes().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        MeetingSummaryResponse response = meetingAiService.extractMeetingNotes(request.rawNotes());
        return ResponseEntity.ok(response);
    }
}