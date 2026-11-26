package com.gozde.mbp205_proje.service;

import com.gozde.mbp205_proje.model.StudySpot;
import com.gozde.mbp205_proje.repository.StudySpotRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudySpotService {

    private final StudySpotRepository repository;

    public StudySpotService(StudySpotRepository repository) {
        this.repository = repository;
    }

    public List<StudySpot> getAllSpots() {
        return repository.findAll();
    }

    public StudySpot addSpot(StudySpot spot) {
        return repository.save(spot);
    }

    public void deleteSpot(Long id) {
        repository.deleteById(id);
    }
}