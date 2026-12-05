package system;

import java.util.ArrayList;
import enums.*;
import model.ComputationRecord;

public class Query {

    private final ArrayList<ComputationRecord> records;

    public Query(ArrayList<ComputationRecord> records) {

        if (records == null) {
            throw new IllegalArgumentException("Records cannot be null.");
        }

        this.records = new ArrayList<>(records);
    }

    // Q1: Find the record with the largest product.
    public ComputationRecord findLargestProduct() {

        if (records.isEmpty()) {
            return null;
        }

        ComputationRecord largest = records.get(0);

        for (int i = 1; i < records.size(); i++) {

            ComputationRecord current = records.get(i);

            int comparison = current.getComputedProduct().compareTo(largest.getComputedProduct());

            if (comparison > 0 ||(comparison == 0 && current.getRecordId() < largest.getRecordId())) {

                largest = current;
            }
        }

        return largest;
    }

    // Q2: Find the computation with the most intermediate steps.
    public ComputationRecord findMostStepIntensive() {

        if (records.isEmpty()) {
            return null;
        }

        ComputationRecord mostSteps = records.get(0);

        for (int i = 1; i < records.size(); i++) {

            ComputationRecord current = records.get(i);

            int currentSteps = current.getSteps().size();
            int maximumSteps = mostSteps.getSteps().size();

            if (currentSteps > maximumSteps ||(currentSteps == maximumSteps &&current.getRecordId() < mostSteps.getRecordId())) {

                mostSteps = current;
            }
        }

        return mostSteps;
    }

    // Q3: Calculate audit totals for Sliding Block records.
    public void printSlidingBlockAuditTotals() {

        int totalLeftZeros = 0;
        int totalRightZeros = 0;
        int totalSingleDigitBlocks = 0;

        for (ComputationRecord record : records) {

            if (record.getEngine().getAlgorithmType() == AlgorithmType.SLIDING_BLOCK) {

                totalLeftZeros += record.getTotalLeftZeros();

                totalRightZeros += record.getTotalRightZeros();

                totalSingleDigitBlocks += record.getTotalSingleDigitBlocks();
            }
        }

        System.out.println( "Q3: Left Zeros: " + totalLeftZeros +" | Right Zeros: " + totalRightZeros +
            " | Single-Digit Blocks: " + totalSingleDigitBlocks);
    }

    // Q4: Count records and steps for both algorithms.
    public void printAlgorithmSummary() {

        int slidingBlockCount = 0;
        int slidingBlockSteps = 0;

        int gradeSchoolCount = 0;
        int gradeSchoolSteps = 0;

        for (ComputationRecord record : records) {

            int steps = record.getSteps().size();

            if (record.getEngine().getAlgorithmType() == AlgorithmType.SLIDING_BLOCK) {

                slidingBlockCount++;
                slidingBlockSteps += steps;

            } else if (record.getEngine().getAlgorithmType() == AlgorithmType.GRADE_SCHOOL) {

                gradeSchoolCount++;
                gradeSchoolSteps += steps;
            }
        }

        System.out.println( "Q4: SLIDING_BLOCK: " + slidingBlockCount + " records (" + slidingBlockSteps + " steps) | " +
            "GRADE_SCHOOL: " +gradeSchoolCount + " records (" +gradeSchoolSteps + " steps)"
        );
    }

    // Execute Q1-Q4 in order.
    public void executeQueries() {

        System.out.println("========== QUERIES ==========");

        // Q1
        ComputationRecord largest = findLargestProduct();

        if (largest != null) {

            System.out.println("Q1: Record #" + largest.getRecordId() +" | " + largest.getEngine().getEngineName() +
                " | " + largest.getEngine().getAlgorithmType() +" | " + largest.getComputedProduct()
            );

        } else {
            System.out.println("Q1: No records available.");
        }

        // Q2
        ComputationRecord mostSteps = findMostStepIntensive();

        if (mostSteps != null) {

            System.out.println("Q2: Record #" + mostSteps.getRecordId() +" | " + mostSteps.getEngine().getEngineName() +
                " | " + mostSteps.getEngine().getAlgorithmType() +" | " + mostSteps.getSteps().size() + " steps"
            );

        } else {
            System.out.println("Q2: No records available.");
        }

        // Q3
        printSlidingBlockAuditTotals();

        // Q4
        printAlgorithmSummary();
    }
}
