package engine;

import java.util.ArrayList;

import adt.BigNaturalNumber;
import enums.AlgorithmType;

/**
 * Each concrete multiplier must implement generateSteps, multiply, and
 * formatTrace (from engine.IStepTraceable).
 *
 * In multiply, generate the steps once, store them with setLastSteps,
 * and return their sum using sumSteps. Use the provided steps and product
 * in formatTrace without recalculating them.
 */
public abstract class AbstractMultiplier implements IStepTraceable {

    private final int engineId;
    private final String engineName;
    private final AlgorithmType algorithmType;
    private final int maxDigitLimit;
    private ArrayList<MultiplicationStep> lastSteps;

    public AbstractMultiplier(int engineId, String engineName, AlgorithmType algorithmType, int maxDigitLimit){
        this.engineId = engineId;
        this.engineName = engineName;
        this.algorithmType = algorithmType;
        this.maxDigitLimit = maxDigitLimit;
        lastSteps = new ArrayList<>(0);
    }

    public int getEngineId(){return engineId;}
    public String getEngineName(){return engineName;}
    public AlgorithmType getAlgorithmType(){return algorithmType;}
    public int getMaxDigitLimit(){return maxDigitLimit;}

    // Returns a copy of the steps from the most recent multiplication.
    public ArrayList<MultiplicationStep> getSteps(){return new ArrayList<>(lastSteps);}

    // Stores a copy of the steps from the latest multiplication.
    protected void setLastSteps(ArrayList<MultiplicationStep> steps){
        lastSteps = new ArrayList<>(steps);
    }

    public abstract BigNaturalNumber multiply(BigNaturalNumber first, BigNaturalNumber second);
    public abstract ArrayList<MultiplicationStep> generateSteps(BigNaturalNumber first, BigNaturalNumber second);

    public abstract AbstractMultiplier clone();

    // Adds the numeric values of the intermediate rows.
    public BigNaturalNumber sumSteps(ArrayList<MultiplicationStep> steps){
        BigNaturalNumber result = new BigNaturalNumber("0");
        for(MultiplicationStep step: steps) {
            result = result.add(step.getValue());
        }
        return result;
    }
}