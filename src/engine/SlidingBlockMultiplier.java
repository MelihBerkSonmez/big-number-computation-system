package engine;

import adt.BigNaturalNumber;
import enums.AlgorithmType;
import java.util.ArrayList;

public class SlidingBlockMultiplier extends AbstractMultiplier {

    public SlidingBlockMultiplier(int engineId, String engineName, int maxDigitLimit) {
        super(engineId, engineName, AlgorithmType.SLIDING_BLOCK, maxDigitLimit);
    }

    @Override
    public BigNaturalNumber multiply(BigNaturalNumber first, BigNaturalNumber second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Operands cannot be null.");
        }

        ArrayList<MultiplicationStep> steps = generateSteps(first, second);
        setLastSteps(steps);
        return sumSteps(steps);
    }

    @Override
    public ArrayList<MultiplicationStep> generateSteps(BigNaturalNumber first, BigNaturalNumber second) {
        int x = first.getLength();
        int y = second.getLength();
        int totalSteps = x + y - 1;

        ArrayList<MultiplicationStep> steps = new ArrayList<>(totalSteps);

        for (int s = 0; s < totalSteps; s++) {

            String blocks = "";
            int singleDigitBlocks = 0;

            for (int i = 0; i < x; i++) {
                int j = y - 1 - s + i;

                if (j >= 0 && j < y) {
                    int product = first.getDigit(i) * second.getDigit(j);

                    if (product < 10) {
                        blocks = blocks + "0";
                        singleDigitBlocks++;
                    }
                    blocks = blocks + product;
                }
            }

            int leftZeros = Math.max(0, s - y + 1);

            int rightZeros = Math.abs(x - 1 - s);

            String kString = "";
            for (int i = 0; i < leftZeros; i++) {
                kString = kString + "0";
            }
            kString = kString + blocks;
            for (int i = 0; i < rightZeros; i++) {
                kString = kString + "0";
            }

            steps.add(new MultiplicationStep(s + 1, leftZeros, rightZeros,
                    singleDigitBlocks, kString, new BigNaturalNumber(kString)));
        }

        return steps;
    }

    @Override
    public String formatTrace(ArrayList<MultiplicationStep> steps, BigNaturalNumber product) {
        StringBuilder trace = new StringBuilder();
        for (MultiplicationStep step : steps) {
            trace.append(" k").append(step.getStepNumber())
                    .append(": ").append(step.getFormattedString())
                    .append(" (Pad: ").append(step.getPaddingDirection())
                    .append(", L:").append(step.getLeftZeros())
                    .append(", R:").append(step.getRightZeros()).append(")\n");
        }
        return trace.append(" Result: ").append(product).toString();
    }

    @Override
    public AbstractMultiplier clone() {
        return new SlidingBlockMultiplier(getEngineId(), getEngineName(), getMaxDigitLimit());
    }
}