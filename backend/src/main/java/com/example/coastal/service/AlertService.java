package com.example.coastal.service;

import com.example.coastal.model.Alert;
import com.example.coastal.model.AlertRequest;
import com.example.coastal.repository.AlertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class AlertService {

    @Autowired
    private AlertRepository alertRepository;

    private static final List<String> AUTHORITIES = Arrays.asList(
            "Sundarbans", "Bhitarkanika", "Pichavaram", "Andhra Pradesh Deltas", "Kerala Mangroves"
    );

    public Alert analyzeAndCreate(AlertRequest req) {
        String location = req.getLocation() == null ? "Unknown" : req.getLocation();
        String authority = mapAuthority(location);
        String threatType = "None";
        String severity = "LOW";
        String message = "No immediate threat.";

        if (req.getWaveHeight() != null && req.getTideHeight() != null) {
            if (req.getWaveHeight() > 4.5 && req.getTideHeight() > 3.0) {
                threatType = "Tsunami";
                severity = "HIGH";
                message = "Tsunami risk detected near " + location;
            }
        }

        if (req.getWindSpeed() != null && req.getPressure() != null) {
            if (req.getWindSpeed() > 120 && req.getPressure() < 990) {
                threatType = "Cyclone";
                severity = "HIGH";
                message = "Cyclone-like conditions near " + location;
            } else if (req.getWindSpeed() > 60 && req.getRainfall() != null && req.getRainfall() > 50) {
                if (!"Cyclone".equals(threatType)) {
                    threatType = "Storm";
                    severity = "MEDIUM";
                    message = "Storm conditions likely near " + location;
                }
            }
        }

        double protectionFactor = 0.0;
        if (req.getMangroveCover() != null && req.getSeagrassDensity() != null) {
            protectionFactor = (req.getMangroveCover() + req.getSeagrassDensity()) / 200.0;
            if (protectionFactor < 0.4 && !"None".equals(threatType)) {
                message += " | Low blue carbon protection (mangrove/seagrass) may increase impact.";
                if ("LOW".equals(severity)) severity = "MEDIUM";
            }
        }

        Alert alert = new Alert(authority, threatType, severity, message);
        return alertRepository.save(alert);
    }

    private String mapAuthority(String location) {
        String loc = location == null ? "" : location.trim().toLowerCase();
        switch (loc) {
            case "sundarbans": return "Sundarbans Blue Carbon Authority";
            case "bhitarkanika": return "Bhitarkanika Blue Carbon Authority";
            case "pichavaram": return "Pichavaram Blue Carbon Authority";
            case "andhra pradesh deltas": return "Andhra Pradesh Delta Blue Carbon Authority";
            case "kerala mangroves": return "Kerala Mangrove Blue Carbon Authority";
            default: return "National Blue Carbon Authority";
        }
    }

    public List<Alert> getAll() {
        return alertRepository.findAll();
    }
}
