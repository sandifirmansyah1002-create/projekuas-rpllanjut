package com.uinjkt.uas.meetingextractor.repository;

import com.uinjkt.uas.meetingextractor.entity.Meeting;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MeetingRepository extends JpaRepository<Meeting, Long> {
    List<Meeting> findAllByOrderByCreatedAtDesc();
}