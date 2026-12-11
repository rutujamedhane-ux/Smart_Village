package com.smartgram.bhayale.controller;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class VillageController {

    @GetMapping("/village")
    public Map<String, Object> getVillageDetails() {
        Map<String, Object> village = new HashMap<>();
        village.put("villageName", "Bhayale");
        village.put("taluka", "Chandwad");
        village.put("district", "Nashik");
        village.put("population", 1965);
        village.put("totalFamilies", 363);
        village.put("totalArea", "3.30 sq km");
        village.put("agriculturalArea", "2.57 sq km");
        village.put("numberOfWards", 3);
        village.put("numberOfFarmers", 320);
        village.put("womenPopulation", 936);
        village.put("childrenPopulation", 264);
        village.put("seniorCitizens", 215);
        village.put("schools", 1);
        village.put("anganwadi", 1);
        village.put("healthCentre", 1);
        village.put("waterSources", "Borewell, Tank, Hand Pump, Well");
        village.put("roads", "Village Roads, National Highway");
        village.put("electricity", "Fully electrified, MSEDCL");
        village.put("importantPlaces", "Gram Panchayat, Bhayale Branch Post Office, School, Temple, Water Tank");
        return village;
    }

    @PutMapping("/village")
    public Map<String, String> updateVillageDetails() {
        return Map.of("message", "Village details updated successfully");
    }
}
