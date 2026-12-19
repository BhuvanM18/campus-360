package com.campus360.repository;

import com.campus360.model.CampusEvent;
import com.campus360.model.EventStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EventRepository extends JpaRepository<CampusEvent, Long> {
    Optional<CampusEvent> findByEventCode(String eventCode);
    List<CampusEvent> findByDepartmentIgnoreCase(String department);
    List<CampusEvent> findByStatus(EventStatus status);
    long countByDepartmentIgnoreCase(String department);
}
