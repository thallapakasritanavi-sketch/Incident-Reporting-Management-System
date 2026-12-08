
package com.fsd.incident.incident_reporting_system.repository;

import com.fsd.incident.incident_reporting_system.model.Incident;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface IncidentRepository extends MongoRepository<Incident, String> {

    List<Incident> findByReporterId(String reporterId);

    List<Incident> findByStatus(String status);

    List<Incident> findByPriority(String priority);
}
