package com.campus360.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "progress_logs")
public class ProgressLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "event_id", nullable = false)
    private Long eventId;

    @Column(name = "day_number", nullable = false)
    private int dayNumber;

    @Column(name = "session_title", nullable = false)
    private String sessionTitle;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "photo_url")
    private String photoUrl;

    @Column(name = "session_attendance")
    private int sessionAttendance;

    @Column(name = "logged_at")
    private LocalDateTime loggedAt = LocalDateTime.now();

    public Long getId() { return id; }
    public Long getEventId() { return eventId; }
    public void setEventId(Long eventId) { this.eventId = eventId; }

    public int getDayNumber() { return dayNumber; }
    public void setDayNumber(int dayNumber) { this.dayNumber = dayNumber; }

    public String getSessionTitle() { return sessionTitle; }
    public void setSessionTitle(String sessionTitle) { this.sessionTitle = sessionTitle; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }

    public int getSessionAttendance() { return sessionAttendance; }
    public void setSessionAttendance(int sessionAttendance) { this.sessionAttendance = sessionAttendance; }

    public LocalDateTime getLoggedAt() { return loggedAt; }
}
