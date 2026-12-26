import algorithms.FIFO;
import algorithms.LRU;
import algorithms.Optimal;
import algorithms.PageReplacement;

import models.SimulationResult;

import services.ConsolePrinter;
import services.MemorySimulator;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n========== Virtual Memory Simulator ==========");
            System.out.println("1. Run Simulation");
            System.out.println("2. Exit");

            System.out.print("Your Choice: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    runSimulation();
                    break;

                case 2:
                    System.out.println("Exiting Virtual Memory Simulator...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // Run one simulation
    private static void runSimulation() {

        List<Integer> referenceString = readReferenceString();

        int frameSize = readFrameSize();

        PageReplacement algorithm = selectAlgorithm();

        MemorySimulator simulator = new MemorySimulator(
                referenceString,
                frameSize,
                algorithm
        );

        SimulationResult result = simulator.simulate();

        ConsolePrinter printer = new ConsolePrinter();

        printer.printResult(result);
    }

    // Read reference string
    private static List<Integer> readReferenceString() {

        List<Integer> pages = new ArrayList<>();

        System.out.println("\nEnter Reference String (separated by spaces):");

        String input = scanner.nextLine();

        String[] values = input.trim().split("\\s+");

        for (String value : values) {
            pages.add(Integer.parseInt(value));
        }

        return pages;
    }

    // Read frame size
    private static int readFrameSize() {

        System.out.print("Enter Number of Frames: ");

        return Integer.parseInt(scanner.nextLine());
    }

    // Select page replacement algorithm
    private static PageReplacement selectAlgorithm() {

        System.out.println("\nChoose Page Replacement Algorithm:");
        System.out.println("1. FIFO");
        System.out.println("2. LRU");
        System.out.println("3. Optimal");

        System.out.print("Your Choice: ");

        int choice = Integer.parseInt(scanner.nextLine());

        return switch (choice) {
            case 1 -> new FIFO();
            case 2 -> new LRU();
            case 3 -> new Optimal();
            default -> throw new IllegalArgumentException(
                    "Invalid Algorithm Choice"
            );
        };
    }
}