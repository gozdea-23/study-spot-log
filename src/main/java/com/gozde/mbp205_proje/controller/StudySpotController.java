package com.gozde.mbp205_proje.controller;

import com.gozde.mbp205_proje.model.StudySpot;
import com.gozde.mbp205_proje.service.StudySpotService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/spots")
public class StudySpotController {

    private final StudySpotService service;

    public StudySpotController(StudySpotService service) {
        this.service = service;
    }

    @GetMapping
    public List<StudySpot> getAllSpots() {
        return service.getAllSpots();
    }

    @PostMapping
    public StudySpot addSpot(@RequestBody StudySpot spot) {
        return service.addSpot(spot);
    }

    @DeleteMapping("/{id}")
    public void deleteSpot(@PathVariable Long id) {
        service.deleteSpot(id);
    }
}