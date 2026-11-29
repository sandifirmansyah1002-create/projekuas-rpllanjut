package com.uinjkt.uas.meetingextractor;

import com.uinjkt.uas.meetingextractor.entity.ActionItem;
import com.uinjkt.uas.meetingextractor.entity.Decision;
import com.uinjkt.uas.meetingextractor.entity.Meeting;
import com.uinjkt.uas.meetingextractor.repository.MeetingRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDate;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seed(MeetingRepository repo) {
        return args -> {
            if (repo.count() > 0) return;

            Meeting m = new Meeting();
            m.setTitle("Rapat Kickoff Proyek UAS");
            m.setMeetingDate(LocalDate.now());
            m.setRawText("Budi akan membuat ERD paling lambat Jumat. Tim sepakat memakai MySQL.");
            m.setSummary("Kickoff proyek, pembagian tugas, dan pemilihan database.");

            ActionItem a = new ActionItem();
            a.setTask("Membuat ERD");
            a.setAssignee("Budi");
            a.setDueDate(LocalDate.now().plusDays(5));
            m.addActionItem(a);

            Decision d = new Decision();
            d.setDescription("Database yang dipakai adalah MySQL");
            m.addDecision(d);

            repo.save(m);
        };
    }
}