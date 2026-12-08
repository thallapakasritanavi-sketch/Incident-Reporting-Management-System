
package com.fsd.incident.incident_reporting_system.controller;

import com.fsd.incident.incident_reporting_system.dto.UserResponse;
import com.fsd.incident.incident_reporting_system.model.User;
import com.fsd.incident.incident_reporting_system.service.UserService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(
            @RequestBody User user) {

        User registeredUser = userService.registerUser(user);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new UserResponse(registeredUser));
    }
}
