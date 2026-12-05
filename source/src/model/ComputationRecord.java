package model;

import adt.BigNaturalNumber;
import engine.*;
import enums.*;
import java.util.ArrayList;

public class ComputationRecord {

    private final int recordId;
    private final AbstractMultiplier engine;
    private final Operand firstOperand;
    private final Operand secondOperand;
    private final BigNaturalNumber computedProduct;
    private final ArrayList<MultiplicationStep> steps;

    private int totalLeftZeros;
    private int totalRightZeros;
    private int totalSingleDigitBlocks;

    private RecordStatus status;

    public ComputationRecord(int recordId, AbstractMultiplier engine, Operand firstOperand,
                             Operand secondOperand, BigNaturalNumber computedProduct, ArrayList<MultiplicationStep> steps) {

        if (engine == null || firstOperand == null ||secondOperand == null || computedProduct == null ||
            steps == null) {
            throw new IllegalArgumentException("Arguments cannot be null.");
        }

        if (recordId <= 0) {
            throw new IllegalArgumentException("Invalid record ID.");
        }

        this.recordId = recordId;
        this.engine = engine;
        this.firstOperand = firstOperand;
        this.secondOperand = secondOperand;
        this.computedProduct = new BigNaturalNumber(computedProduct);
        this.steps = new ArrayList<>(steps);
        this.status = RecordStatus.COMPLETED;

        calculateAuditMetrics();
    }

    private void calculateAuditMetrics() {

        totalLeftZeros = 0;
        totalRightZeros = 0;
        totalSingleDigitBlocks = 0;

        for (MultiplicationStep step : steps) {
            totalLeftZeros += step.getLeftZeros();
            totalRightZeros += step.getRightZeros();
            totalSingleDigitBlocks += step.getSingleDigitBlockCount();
        }
    }

    public int getRecordId() {
        return recordId;
    }

    public AbstractMultiplier getEngine() {
        return engine;
    }

    public Operand getFirstOperand() {
        return firstOperand;
    }

    public Operand getSecondOperand() {
        return secondOperand;
    }

    public BigNaturalNumber getComputedProduct() {
        return new BigNaturalNumber(computedProduct);
    }

    public ArrayList<MultiplicationStep> getSteps() {
        return new ArrayList<>(steps);
    }

    public int getTotalLeftZeros() {
        return totalLeftZeros;
    }

    public int getTotalRightZeros() {
        return totalRightZeros;
    }

    public int getTotalSingleDigitBlocks() {
        return totalSingleDigitBlocks;
    }

    public RecordStatus getStatus() {
        return status;
    }

    public void markAsVerified() {
        
        if (status == RecordStatus.COMPLETED) {
            status = RecordStatus.VERIFIED;
        }
    }

    @Override
    public String toString() {
        return "SUCCESS | Record #" + recordId
                + " | " + engine.getAlgorithmType()
                + " | Steps: " + steps.size()
                + " | Product: " + computedProduct;
    }
}
