package com.example.coastal.controller;

import com.example.coastal.model.Alert;
import com.example.coastal.model.AlertRequest;
import com.example.coastal.service.AlertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/alerts")
@CrossOrigin(origins = "*")
public class AlertController {

    @Autowired
    private AlertService alertService;

    @PostMapping("/trigger")
    public ResponseEntity<Alert> trigger(@Valid @RequestBody AlertRequest request) {
        Alert a = alertService.analyzeAndCreate(request);
        return ResponseEntity.ok(a);
    }

    @GetMapping
    public ResponseEntity<List<Alert>> getAll() {
        return ResponseEntity.ok(alertService.getAll());
    }
}
