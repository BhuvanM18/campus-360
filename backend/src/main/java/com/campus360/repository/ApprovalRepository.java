package com.campus360.repository;

import com.campus360.model.ApprovalRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApprovalRepository extends JpaRepository<ApprovalRecord, Long> {
    List<ApprovalRecord> findByEventIdOrderByDecidedAtAsc(Long eventId);
}
