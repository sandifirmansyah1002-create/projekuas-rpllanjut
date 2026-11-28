package com.uinjkt.uas.meetingextractor.dto;

public record TaskItem(
        String taskName,
        String assignee,
        String priority,
        String estimatedDeadline
) {}