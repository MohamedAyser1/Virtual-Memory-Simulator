package services;

import models.SimulationResult;
import models.SimulationStep;

public class ConsolePrinter {

    public void printResult(SimulationResult result) {

        printHeader(result);
        printSteps(result);
        printSummary(result);
    }

    private void printHeader(SimulationResult result) {

        System.out.println("\nAlgorithm: " + result.getAlgorithmName());

        System.out.println("\nReference\tFrames\t\tResult");
    }

    private void printSteps(SimulationResult result) {

        for (SimulationStep step : result.getSteps()) {

            System.out.println(
                    step.getCurrentPage()
                            + "\t\t"
                            + step.getFrames()
                            + "\t\t"
                            + step.getStatus()
            );
        }
    }

    private void printSummary(SimulationResult result) {

        System.out.println("\n========== Simulation Results ==========");

        System.out.println(
                "Total References: " + result.getTotalReferences()
        );

        System.out.println(
                "Page Hits: " + result.getPageHits()
        );

        System.out.println(
                "Page Faults: " + result.getPageFaults()
        );

        System.out.printf(
                "Hit Ratio: %.2f%%%n",
                result.getHitRatio()
        );

        System.out.printf(
                "Fault Ratio: %.2f%%%n",
                result.getFaultRatio()
        );
    }
}