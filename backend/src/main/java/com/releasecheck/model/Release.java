package com.releasecheck.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "releases")
public class Release {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime dueDate;

    @Column(columnDefinition = "TEXT")
    private String additionalInfo;

    // ---- Steps (static for all releases) ----

    private boolean stepPrMerged = false;
    private boolean stepChangelogUpdated = false;
    private boolean stepTestsPassing = false;
    private boolean stepReleaseCreated = false;
    private boolean stepDeployedDemo = false;
    private boolean stepTestedDemo = false;
    private boolean stepDeployedProd = false;

    // ---- Constructors ----

    public Release() {}

    // ---- Computed Status ----
    @Transient
    public String getStatus() {

        List<Boolean> steps = List.of(
                stepPrMerged,
                stepChangelogUpdated,
                stepTestsPassing,
                stepReleaseCreated,
                stepDeployedDemo,
                stepTestedDemo,
                stepDeployedProd
        );

        boolean anyCompleted = steps.stream().anyMatch(Boolean::booleanValue);
        boolean allCompleted = steps.stream().allMatch(Boolean::booleanValue);

        if (!anyCompleted) return "planned";
        if (allCompleted) return "done";
        return "ongoing";
    }

    // ---- Getters & Setters ----

    public UUID getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDateTime getDueDate() { return dueDate; }
    public void setDueDate(LocalDateTime dueDate) { this.dueDate = dueDate; }

    public String getAdditionalInfo() { return additionalInfo; }
    public void setAdditionalInfo(String additionalInfo) { this.additionalInfo = additionalInfo; }

    public boolean isStepPrMerged() { return stepPrMerged; }
    public void setStepPrMerged(boolean stepPrMerged) { this.stepPrMerged = stepPrMerged; }

    public boolean isStepChangelogUpdated() { return stepChangelogUpdated; }
    public void setStepChangelogUpdated(boolean stepChangelogUpdated) { this.stepChangelogUpdated = stepChangelogUpdated; }

    public boolean isStepTestsPassing() { return stepTestsPassing; }
    public void setStepTestsPassing(boolean stepTestsPassing) { this.stepTestsPassing = stepTestsPassing; }

    public boolean isStepReleaseCreated() { return stepReleaseCreated; }
    public void setStepReleaseCreated(boolean stepReleaseCreated) { this.stepReleaseCreated = stepReleaseCreated; }

    public boolean isStepDeployedDemo() { return stepDeployedDemo; }
    public void setStepDeployedDemo(boolean stepDeployedDemo) { this.stepDeployedDemo = stepDeployedDemo; }

    public boolean isStepTestedDemo() { return stepTestedDemo; }
    public void setStepTestedDemo(boolean stepTestedDemo) { this.stepTestedDemo = stepTestedDemo; }

    public boolean isStepDeployedProd() { return stepDeployedProd; }
    public void setStepDeployedProd(boolean stepDeployedProd) { this.stepDeployedProd = stepDeployedProd; }
}