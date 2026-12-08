
package com.fsd.incident.incident_reporting_system.service;

import com.fsd.incident.incident_reporting_system.model.Incident;
import com.fsd.incident.incident_reporting_system.repository.IncidentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;

    public IncidentService(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    public Incident createIncident(Incident incident) {

        if (incident.getPriority() == null ||
                !List.of("LOW", "MEDIUM", "HIGH")
                        .contains(incident.getPriority().toUpperCase())) {
            throw new IllegalArgumentException("Invalid incident priority");
        }

        incident.setPriority(incident.getPriority().toUpperCase());
        incident.setStatus("OPEN");

        return incidentRepository.save(incident);
    }

    public List<Incident> getAllIncidents() {
        return incidentRepository.findAll();
    }

    public List<Incident> getIncidentsByReporter(String reporterId) {
        return incidentRepository.findByReporterId(reporterId);
    }

    public Incident updateIncident(String id, String newStatus,
                                   String newPriority) {

        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Incident not found"));

        if (newPriority != null && !newPriority.isBlank()) {

            String oldPriority = incident.getPriority().toUpperCase();
            String updatedPriority = newPriority.toUpperCase();

            int oldLevel = getPriorityLevel(oldPriority);
            int newLevel = getPriorityLevel(updatedPriority);

            if (newLevel < oldLevel) {
                throw new IllegalArgumentException(
                        "Incident priority cannot be downgraded");
            }

            incident.setPriority(updatedPriority);
        }

        if (newStatus != null && !newStatus.isBlank()) {
            incident.setStatus(newStatus.toUpperCase());
        }

        return incidentRepository.save(incident);
    }

    private int getPriorityLevel(String priority) {

        return switch (priority) {
            case "LOW" -> 1;
            case "MEDIUM" -> 2;
            case "HIGH" -> 3;
            default -> throw new IllegalArgumentException(
                    "Invalid incident priority");
        };
    }
}
