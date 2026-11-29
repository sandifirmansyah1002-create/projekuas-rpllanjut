package com.uinjkt.uas.meetingextractor.repository;

import com.uinjkt.uas.meetingextractor.entity.Decision;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DecisionRepository extends JpaRepository<Decision, Long> {
    List<Decision> findByMeetingId(Long meetingId);
}