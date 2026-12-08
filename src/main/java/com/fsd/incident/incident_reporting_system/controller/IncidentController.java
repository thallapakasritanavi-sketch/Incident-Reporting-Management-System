
package com.fsd.incident.incident_reporting_system.controller;

import com.fsd.incident.incident_reporting_system.model.Incident;
import com.fsd.incident.incident_reporting_system.service.IncidentService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidents")
@CrossOrigin(origins = "http://localhost:5173")
public class IncidentController {

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    @PostMapping
    public ResponseEntity<Incident> createIncident(
            @RequestBody Incident incident) {

        Incident createdIncident =
                incidentService.createIncident(incident);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdIncident);
    }

    @GetMapping
    public ResponseEntity<List<Incident>> getAllIncidents() {

        return ResponseEntity.ok(
                incidentService.getAllIncidents());
    }

    @GetMapping("/reporter/{reporterId}")
    public ResponseEntity<List<Incident>> getIncidentsByReporter(
            @PathVariable String reporterId) {

        return ResponseEntity.ok(
                incidentService.getIncidentsByReporter(reporterId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Incident> updateIncident(
            @PathVariable String id,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String priority) {

        Incident updatedIncident =
                incidentService.updateIncident(id, status, priority);

        return ResponseEntity.ok(updatedIncident);
    }
}
