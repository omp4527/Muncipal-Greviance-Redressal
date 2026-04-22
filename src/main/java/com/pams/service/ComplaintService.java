package com.pams.service;

import com.pams.repository.ComplaintRepository;
import com.pams.repository.MaintenanceLogRepository;
import com.pams.repository.TechnicianRepository;
import com.pams.repository.UserRepository;
import com.pams.model.Complaint;
import com.pams.model.MaintenanceLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private MaintenanceLogRepository maintenanceLogRepository;

    @Autowired
    private TechnicianRepository technicianRepository;

    @Autowired
    private UserRepository userRepository;

    // Populates transient display-only fields (user name, technician name)
    private Complaint populateNames(Complaint c) {
        if (c.getUserId() != null) {
            userRepository.findById(c.getUserId()).ifPresent(u -> c.setUserName(u.getName()));
        }
        if (c.getTechnicianId() != null) {
            technicianRepository.findById(c.getTechnicianId()).ifPresent(t -> c.setTechnicianName(t.getName()));
        }
        return c;
    }

    public boolean saveComplaint(Complaint complaint) {
        try {
            complaintRepository.save(complaint);
            return true;
        } catch (Exception e) {
            System.err.println("[ComplaintService] Save failed: " + e.getMessage());
            return false;
        }
    }

    public List<Complaint> getComplaintsByUser(Long userId) {
        return complaintRepository.findByUserIdOrderByFaultDateDesc(userId)
                .stream().map(this::populateNames).collect(Collectors.toList());
    }

    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAllByOrderByFaultDateDesc()
                .stream().map(this::populateNames).collect(Collectors.toList());
    }

    public Complaint getComplaintById(Long id) {
        Complaint c = complaintRepository.findById(id).orElse(null);
        if (c != null) populateNames(c);
        return c;
    }

    public boolean updateStatus(Long complaintId, String newStatus, String adminMessage, Long technicianId) {
        Complaint existing = complaintRepository.findById(complaintId).orElse(null);
        if (existing == null) return false;
        // Prevent modifying already-resolved complaints
        if ("RESOLVED".equals(existing.getStatus())) return false;

        existing.setStatus(newStatus);
        existing.setAdminMessage(adminMessage);

        Long oldTechnicianId = existing.getTechnicianId();
        existing.setTechnicianId(technicianId);
        complaintRepository.save(existing);

        // Create maintenance log entry
        MaintenanceLog log = new MaintenanceLog();
        log.setComplaintId(complaintId);
        log.setTechnicianId(technicianId);
        log.setActionTaken("Status changed to " + newStatus +
                (adminMessage != null && !adminMessage.isEmpty() ? ". Note: " + adminMessage : ""));
        log.setLogDate(LocalDateTime.now());
        maintenanceLogRepository.save(log);

        // Update technician availability
        if (technicianId != null) {
            if (oldTechnicianId != null && !oldTechnicianId.equals(technicianId)) {
                technicianRepository.findById(oldTechnicianId)
                        .ifPresent(t -> { t.setAvailable(true); technicianRepository.save(t); });
            }
            technicianRepository.findById(technicianId).ifPresent(t -> {
                t.setAvailable("RESOLVED".equals(newStatus));
                technicianRepository.save(t);
            });
        } else if (oldTechnicianId != null) {
            technicianRepository.findById(oldTechnicianId)
                    .ifPresent(t -> { t.setAvailable(true); technicianRepository.save(t); });
        }

        return true;
    }

    public long countByStatus(String status) {
        return complaintRepository.countByStatus(status);
    }

    public long countByUserAndStatus(Long userId, String status) {
        return complaintRepository.countByUserIdAndStatus(userId, status);
    }
}
