package services;

import algorithms.PageReplacement;
import models.SimulationResult;
import models.SimulationStep;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MemorySimulator {

    private final List<Integer> referenceString;
    private final int frameSize;
    private final PageReplacement algorithm;

    private final List<Integer> frames;
    private final Map<Integer, Integer> loadedAt;
    private final Map<Integer, Integer> lastUsed;

    private final List<SimulationStep> steps;

    private int pageHits;
    private int pageFaults;

    public MemorySimulator(
            List<Integer> referenceString,
            int frameSize,
            PageReplacement algorithm
    ) {
        this.referenceString = new ArrayList<>(referenceString);
        this.frameSize = frameSize;
        this.algorithm = algorithm;

        this.frames = new ArrayList<>();
        this.loadedAt = new HashMap<>();
        this.lastUsed = new HashMap<>();

        this.steps = new ArrayList<>();

        this.pageHits = 0;
        this.pageFaults = 0;
    }

    // Main simulation method
    public SimulationResult simulate() {

        if (frameSize <= 0) {
            throw new IllegalArgumentException(
                    "Frame size must be positive"
            );
        }

        for (int i = 0; i < referenceString.size(); i++) {
            processPage(referenceString.get(i), i);
        }

        return new SimulationResult(
                algorithm.getName(),
                referenceString.size(),
                pageHits,
                pageFaults,
                steps
        );
    }

    // Process one page reference
    private void processPage(int currentPage, int currentIndex) {

        if (frames.contains(currentPage)) {
            handlePageHit(currentPage, currentIndex);
            recordStep(currentPage, true);
        } else {
            handlePageFault(currentPage, currentIndex);
            recordStep(currentPage, false);
        }
    }

    // Handle Page Hit
    private void handlePageHit(int currentPage, int currentIndex) {

        pageHits++;

        updatePageInfo(currentPage, currentIndex);
    }

    // Handle Page Fault
    private void handlePageFault(int currentPage, int currentIndex) {

        pageFaults++;

        if (frames.size() < frameSize) {
            loadPage(currentPage, currentIndex);
        } else {
            replacePage(currentPage, currentIndex);
        }
    }

    // Load a page into an empty frame
    private void loadPage(int currentPage, int currentIndex) {

        frames.add(currentPage);

        updatePageInfo(currentPage, currentIndex);
    }

    // Replace an existing page
    private void replacePage(int currentPage, int currentIndex) {

        int victim = algorithm.selectVictim(
                frames,
                referenceString,
                currentIndex,
                loadedAt,
                lastUsed
        );

        frames.remove(Integer.valueOf(victim));

        loadedAt.remove(victim);
        lastUsed.remove(victim);

        loadPage(currentPage, currentIndex);
    }

    // Update page loading and usage information
    private void updatePageInfo(int page, int currentIndex) {

        if (!loadedAt.containsKey(page)) {
            loadedAt.put(page, currentIndex);
        }

        lastUsed.put(page, currentIndex);
    }

    // Record the current simulation step
    private void recordStep(int currentPage, boolean hit) {

        steps.add(
                new SimulationStep(currentPage, frames, hit)
        );
    }
}