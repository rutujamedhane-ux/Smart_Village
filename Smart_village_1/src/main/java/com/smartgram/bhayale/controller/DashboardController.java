package com.smartgram.bhayale.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class DashboardController {

    @GetMapping("/member/dashboard")
    @PreAuthorize("hasRole('MEMBER')")
    public Map<String, Object> memberDashboard() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("villageName", "Bhayale");
        stats.put("population", 6500);
        stats.put("families", 1200);
        stats.put("women", 3100);
        stats.put("children", 1400);
        stats.put("farmers", 430);
        stats.put("villageArea", "18.5 sq km");
        stats.put("notices", 3);
        stats.put("events", 2);
        return stats;
    }

    @GetMapping("/sarpanch/dashboard")
    @PreAuthorize("hasRole('SARPANCH')")
    public Map<String, Object> sarpanchDashboard() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalMembers", 1520);
        stats.put("pendingRegistrations", 18);
        stats.put("pendingComplaints", 9);
        stats.put("activeSchemes", 12);
        stats.put("upcomingEvents", 5);
        stats.put("totalFunds", 4200000);
        stats.put("fundsSpent", 2800000);
        stats.put("waterStatus", "Stable");
        return stats;
    }
}
