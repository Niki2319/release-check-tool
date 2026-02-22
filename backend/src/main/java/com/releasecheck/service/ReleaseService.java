package com.releasecheck.service;

import com.releasecheck.model.Release;
import com.releasecheck.repository.ReleaseRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class ReleaseService {

    private final ReleaseRepository releaseRepository;

    public ReleaseService(ReleaseRepository releaseRepository) {
        this.releaseRepository = releaseRepository;
    }

    // Create
    public Release createRelease(Release release) {
        return releaseRepository.save(release);
    }

    // Get All
    @Transactional(readOnly = true)
    public List<Release> getAllReleases() {
        return releaseRepository.findAll();
    }

    // Get By Id
    @Transactional(readOnly = true)
    public Release getReleaseById(UUID id) {
        return releaseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Release not found with id: " + id));
    }

    // Update
    public Release updateRelease(UUID id, Release updatedRelease) {
        Release existing = getReleaseById(id);

        existing.setName(updatedRelease.getName());
        existing.setDueDate(updatedRelease.getDueDate());
        existing.setAdditionalInfo(updatedRelease.getAdditionalInfo());

        return releaseRepository.save(existing);
    }

    // Delete
    public void deleteRelease(UUID id) {
        Release existing = getReleaseById(id);
        releaseRepository.delete(existing);
    }
}