package com.gozde.mbp205_proje.repository;

import com.gozde.mbp205_proje.model.StudySpot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudySpotRepository extends JpaRepository<StudySpot, Long> {
}