package com.example.museum.service;

import com.example.museum.entity.Artifact;
import com.example.museum.repository.ArtifactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ArtifactService {

    private final ArtifactRepository artifactRepository;

    public Page<Artifact> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        return artifactRepository.findAll(pageable);
    }

    public Page<Artifact> search(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        return artifactRepository.searchByKeyword(keyword, pageable);
    }

    public Optional<Artifact> findById(Long id) {
        return artifactRepository.findById(id);
    }

    public void save(Artifact artifact) {
        artifactRepository.save(artifact);
    }

    public void deleteById(Long id) {
        artifactRepository.deleteById(id);
    }
}

