package models;

import java.util.ArrayList;
import java.util.List;

public class SimulationStep {

    private final int currentPage;
    private final List<Integer> frames;
    private final boolean hit;

    public SimulationStep(int currentPage, List<Integer> frames, boolean hit) {
        this.currentPage = currentPage;
        this.frames = new ArrayList<>(frames);
        this.hit = hit;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public List<Integer> getFrames() {
        return new ArrayList<>(frames);
    }

    public boolean isHit() {
        return hit;
    }

    public String getStatus() {
        return hit ? "Hit" : "Fault";
    }
}