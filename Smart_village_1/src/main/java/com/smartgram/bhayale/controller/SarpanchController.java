package com.smartgram.bhayale.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SarpanchController {

    @GetMapping("/sarpanch/summary")
    @PreAuthorize("hasRole('SARPANCH')")
    public Map<String, Object> summary() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("totalMembers", 1520);
        payload.put("pendingRegistrations", 18);
        payload.put("pendingComplaints", 9);
        payload.put("activeSchemes", 12);
        payload.put("upcomingEvents", 5);
        payload.put("fundsSpent", 2800000);
        payload.put("waterStatus", "Operational");
        return payload;
    }
}
