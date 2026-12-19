package com.campus360.repository;

import com.campus360.model.ProgressLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProgressLogRepository extends JpaRepository<ProgressLog, Long> {
    List<ProgressLog> findByEventIdOrderByDayNumberAsc(Long eventId);
}
