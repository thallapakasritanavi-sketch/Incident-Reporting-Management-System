
package com.fsd.incident.incident_reporting_system.controller;

import com.fsd.incident.incident_reporting_system.dto.LoginRequest;
import com.fsd.incident.incident_reporting_system.dto.LoginResponse;
import com.fsd.incident.incident_reporting_system.service.AuthService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request) {

        LoginResponse response = authService.login(request);

        return ResponseEntity.ok(response);
    }
}
