package com.uinjkt.uas.meetingextractor.dto;

import java.util.List;

public record MeetingSummaryResponse(
        String summary,
        List<TaskItem> actionItems
) {}