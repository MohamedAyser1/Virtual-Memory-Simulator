package models;

import java.util.ArrayList;
import java.util.List;

public class SimulationResult {

    private final String algorithmName;
    private final int totalReferences;
    private final int pageHits;
    private final int pageFaults;
    private final List<SimulationStep> steps;

    public SimulationResult(
            String algorithmName,
            int totalReferences,
            int pageHits,
            int pageFaults,
            List<SimulationStep> steps
    ) {
        this.algorithmName = algorithmName;
        this.totalReferences = totalReferences;
        this.pageHits = pageHits;
        this.pageFaults = pageFaults;
        this.steps = new ArrayList<>(steps);
    }

    public String getAlgorithmName() {
        return algorithmName;
    }

    public int getTotalReferences() {
        return totalReferences;
    }

    public int getPageHits() {
        return pageHits;
    }

    public int getPageFaults() {
        return pageFaults;
    }

    public List<SimulationStep> getSteps() {
        return new ArrayList<>(steps);
    }

    public double getHitRatio() {
        if (totalReferences == 0) {
            return 0;
        }

        return (double) pageHits / totalReferences * 100;
    }

    public double getFaultRatio() {
        if (totalReferences == 0) {
            return 0;
        }

        return (double) pageFaults / totalReferences * 100;
    }
}