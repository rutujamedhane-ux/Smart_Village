package com.smartgram.bhayale.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/public")
public class PublicController {

    @GetMapping("/dashboard")
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> dashboard = new HashMap<>();
        dashboard.put("villageName", "Bhayale");
        dashboard.put("totalVillagePopulation", 6500);
        dashboard.put("totalFamilies", 1200);
        dashboard.put("totalWomen", 3100);
        dashboard.put("totalChildren", 1400);
        dashboard.put("totalFarmers", 430);
        dashboard.put("villageArea", "18.5 sq km");
        dashboard.put("notices", 3);
        dashboard.put("events", 2);
        return dashboard;
    }
}
