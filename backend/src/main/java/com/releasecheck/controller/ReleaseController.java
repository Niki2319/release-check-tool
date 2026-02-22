package com.releasecheck.controller;

import com.releasecheck.model.Release;
import com.releasecheck.service.ReleaseService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/releases")
@CrossOrigin(origins = "*") // allow frontend connection
public class ReleaseController {

    private final ReleaseService releaseService;

    public ReleaseController(ReleaseService releaseService) {
        this.releaseService = releaseService;
    }

    // Create Release

    @PostMapping
    public ResponseEntity<Release> createRelease(@Valid @RequestBody Release release) {
        return ResponseEntity.ok(releaseService.createRelease(release));
    }

    // Get All Releases

    @GetMapping
    public ResponseEntity<List<Release>> getAllReleases() {
        return ResponseEntity.ok(releaseService.getAllReleases());
    }

    // Get Release By ID

    @GetMapping("/{id}")
    public ResponseEntity<Release> getReleaseById(@PathVariable UUID id) {
        return ResponseEntity.ok(releaseService.getReleaseById(id));
    }

    // Update Release (name, dueDate, info)

    @PutMapping("/{id}")
    public ResponseEntity<Release> updateRelease(
            @PathVariable UUID id,
            @RequestBody Release release) {
        return ResponseEntity.ok(releaseService.updateRelease(id, release));
    }
   
    // Delete Release 

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRelease(@PathVariable UUID id) {
        releaseService.deleteRelease(id);
        return ResponseEntity.noContent().build();
    }
}