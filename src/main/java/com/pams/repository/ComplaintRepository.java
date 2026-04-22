package com.pams.repository;

import com.pams.model.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByUserIdOrderByFaultDateDesc(Long userId);
    List<Complaint> findAllByOrderByFaultDateDesc();
    long countByStatus(String status);
    long countByUserIdAndStatus(Long userId, String status);
}
