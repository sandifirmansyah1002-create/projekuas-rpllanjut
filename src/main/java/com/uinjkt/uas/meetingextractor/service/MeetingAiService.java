package com.uinjkt.uas.meetingextractor.service;

import com.uinjkt.uas.meetingextractor.dto.MeetingSummaryResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Service;

@Service
public class MeetingAiService {

    private final ChatClient chatClient;

    public MeetingAiService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public MeetingSummaryResponse extractMeetingNotes(String rawNotes) {
        var outputConverter = new BeanOutputConverter<>(MeetingSummaryResponse.class);
        String formatInstructions = outputConverter.getFormat();

        String systemPrompt = """
                Kamu adalah asisten sekretaris profesional. Tugasmu menganalisis catatan rapat kelompok/organisasi yang berantakan.
                
                Lakukan dua hal berikut:
                1. Buat ringkasan singkat dan jelas mengenai inti pembahasan rapat (field: summary).
                2. Ekstrak seluruh daftar tugas/action items yang muncul (field: actionItems) dengan rincian:
                   - taskName: deskripsi tugas yang harus dikerjakan.
                   - assignee: nama orang/divisi yang ditugaskan (isi "Belum ditentukan" jika tidak disebut).
                   - priority: tentukan "HIGH", "MEDIUM", atau "LOW" berdasarkan urgensi konteks.
                   - estimatedDeadline: estimasi tenggat waktu (isi "Tidak disebutkan" jika tidak ada).
                
                Gunakan Bahasa Indonesia yang rapi. Kembalikan HANYA JSON valid tanpa blok markdown ```json sesuai format berikut:
                {format}
                """;

        String responseText = chatClient.prompt()
                .system(s -> s.text(systemPrompt).param("format", formatInstructions))
                .user("Berikut adalah catatan rapat mentahnya:\n\n" + rawNotes)
                .call()
                .content();

        return outputConverter.convert(responseText);
    }
}