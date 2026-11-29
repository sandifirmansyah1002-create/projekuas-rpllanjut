package com.uinjkt.uas.meetingextractor.repository;

import com.uinjkt.uas.meetingextractor.entity.ActionItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ActionItemRepository extends JpaRepository<ActionItem, Long> {
    List<ActionItem> findByMeetingId(Long meetingId);
    List<ActionItem> findByStatus(String status);
}