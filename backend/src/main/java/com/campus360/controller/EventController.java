package com.campus360.controller;

import com.campus360.model.CampusEvent;
import com.campus360.model.ProgressLog;
import com.campus360.repository.EventRepository;
import com.campus360.service.EventLifecycleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventRepository eventRepository;
    private final EventLifecycleService lifecycleService;

    public EventController(EventRepository eventRepository, EventLifecycleService lifecycleService) {
        this.eventRepository = eventRepository;
        this.lifecycleService = lifecycleService;
    }

    @GetMapping
    public List<CampusEvent> listAllEvents() {
        return eventRepository.findAll();
    }

    @GetMapping("/metrics")
    public Map<String, Object> metrics() {
        return lifecycleService.getDashboardMetrics();
    }

    @PostMapping
    public ResponseEntity<CampusEvent> createProposal(@RequestBody CampusEvent event) {
        return ResponseEntity.ok(lifecycleService.createProposal(event));
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<CampusEvent> approve(@PathVariable Long id, @RequestBody Map<String, String> body) {
        Long reviewerId = Long.parseLong(body.getOrDefault("reviewerId", "1"));
        String stage = body.getOrDefault("stage", "HOD");
        String decision = body.getOrDefault("decision", "APPROVED");
        String comments = body.getOrDefault("comments", "");
        return ResponseEntity.ok(lifecycleService.processApproval(id, reviewerId, stage, decision, comments));
    }

    @PostMapping("/{id}/poster")
    public ResponseEntity<CampusEvent> launchPoster(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(lifecycleService.launchPoster(id, body.get("posterUrl")));
    }

    @PostMapping("/{id}/progress")
    public ResponseEntity<ProgressLog> addProgress(@PathVariable Long id, @RequestBody ProgressLog log) {
        return ResponseEntity.ok(lifecycleService.addProgressLog(id, log));
    }

    @PostMapping("/{id}/archive")
    public ResponseEntity<CampusEvent> archive(@PathVariable Long id) {
        return ResponseEntity.ok(lifecycleService.verifyAndArchive(id));
    }
}
