package com.campus360.service;

import com.campus360.model.*;
import com.campus360.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.Year;
import java.util.List;
import java.util.Map;

@Service
public class EventLifecycleService {

    private final EventRepository eventRepository;
    private final ApprovalRepository approvalRepository;
    private final ProgressLogRepository progressLogRepository;

    public EventLifecycleService(EventRepository eventRepository,
                                 ApprovalRepository approvalRepository,
                                 ProgressLogRepository progressLogRepository) {
        this.eventRepository = eventRepository;
        this.approvalRepository = approvalRepository;
        this.progressLogRepository = progressLogRepository;
    }

    public CampusEvent createProposal(CampusEvent event) {
        String dept = event.getDepartment().toUpperCase().replaceAll("[^A-Z0-9]", "");
        long nextSeq = eventRepository.countByDepartmentIgnoreCase(event.getDepartment()) + 1;
        String code = String.format("CAMPUS-%s-%d-%04d", dept, Year.now().getValue(), nextSeq);
        event.setEventCode(code);
        event.setStatus(EventStatus.PENDING_HOD);
        event.setLifecycleStage(2);
        return eventRepository.save(event);
    }

    public CampusEvent processApproval(Long eventId, Long reviewerId, String stage, String decision, String comments) {
        CampusEvent event = eventRepository.findById(eventId)
                .orElseThrow(() -> new IllegalArgumentException("Event not found: " + eventId));

        ApprovalRecord record = new ApprovalRecord();
        record.setEventId(eventId);
        record.setReviewerId(reviewerId);
        record.setStage(stage.toUpperCase());
        record.setDecision(decision.toUpperCase());
        record.setComments(comments);
        approvalRepository.save(record);

        if ("REJECTED".equalsIgnoreCase(decision)) {
            event.setStatus(EventStatus.REJECTED);
        } else if ("HOD".equalsIgnoreCase(stage)) {
            event.setStatus(EventStatus.PENDING_PRINCIPAL);
            event.setLifecycleStage(4);
        } else if ("PRINCIPAL".equalsIgnoreCase(stage)) {
            event.setStatus(EventStatus.APPROVED);
            event.setLifecycleStage(6);
        }
        return eventRepository.save(event);
    }

    public CampusEvent launchPoster(Long eventId, String posterUrl) {
        CampusEvent event = eventRepository.findById(eventId)
                .orElseThrow(() -> new IllegalArgumentException("Event not found: " + eventId));
        event.setPosterUrl(posterUrl);
        event.setStatus(EventStatus.POSTER_LAUNCHED);
        event.setLifecycleStage(8);
        return eventRepository.save(event);
    }

    public ProgressLog addProgressLog(Long eventId, ProgressLog log) {
        CampusEvent event = eventRepository.findById(eventId)
                .orElseThrow(() -> new IllegalArgumentException("Event not found: " + eventId));
        log.setEventId(eventId);
        ProgressLog saved = progressLogRepository.save(log);
        event.setAttendanceCount(event.getAttendanceCount() + log.getSessionAttendance());
        event.setStatus(EventStatus.ONGOING);
        event.setLifecycleStage(Math.min(12, Math.max(event.getLifecycleStage(), 10)));
        eventRepository.save(event);
        return saved;
    }

    public CampusEvent verifyAndArchive(Long eventId) {
        CampusEvent event = eventRepository.findById(eventId)
                .orElseThrow(() -> new IllegalArgumentException("Event not found: " + eventId));
        List<ProgressLog> logs = progressLogRepository.findByEventIdOrderByDayNumberAsc(eventId);
        String autoReport = String.format(
                "Verified Completion Report for %s (%s) | Dept: %s | Sessions Logged: %d | Total Attendance: %d",
                event.getTitle(), event.getEventCode(), event.getDepartment(), logs.size(), event.getAttendanceCount()
        );
        event.setReportSummary(autoReport);
        event.setStatus(EventStatus.VERIFIED_ARCHIVED);
        event.setLifecycleStage(15);
        event.setArchivedAt(LocalDateTime.now());
        return eventRepository.save(event);
    }

    public Map<String, Object> getDashboardMetrics() {
        List<CampusEvent> all = eventRepository.findAll();
        long ongoing = all.stream().filter(e -> e.getStatus() == EventStatus.ONGOING).count();
        long verified = all.stream().filter(e -> e.getStatus() == EventStatus.VERIFIED_ARCHIVED).count();
        long pending = all.stream().filter(e -> e.getStatus() == EventStatus.PENDING_HOD || e.getStatus() == EventStatus.PENDING_PRINCIPAL).count();
        return Map.of(
                "totalEvents", all.size(),
                "ongoing", ongoing,
                "verified", verified,
                "pendingApprovals", pending
        );
    }
}
