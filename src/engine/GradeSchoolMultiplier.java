package engine;

import java.util.ArrayList;
import adt.BigNaturalNumber;
import enums.AlgorithmType;

public class GradeSchoolMultiplier extends AbstractMultiplier {

    public GradeSchoolMultiplier(int engineId, String engineName, int maxDigitLimit){
        super(engineId, engineName, AlgorithmType.GRADE_SCHOOL, maxDigitLimit);
    }

    // Stores the intermediate rows and returns their sum.
    @Override
    public BigNaturalNumber multiply(BigNaturalNumber first, BigNaturalNumber second){
        ArrayList<MultiplicationStep> steps = generateSteps(first, second);
        setLastSteps(steps);
        return sumSteps(steps);
    }

    // Builds one shifted partial product per digit of the second operand, from right to left.
    @Override 
    public ArrayList<MultiplicationStep> generateSteps(BigNaturalNumber first, BigNaturalNumber second){
        ArrayList<MultiplicationStep> steps = new ArrayList<>(second.getLength());
        int stepNumber = 1;

        for(int secondIndex = second.getLength() - 1; secondIndex >= 0; secondIndex--){
            int[] total = new int[first.getLength() + 1]; 
            for(int firstIndex = first.getLength() - 1; firstIndex >= 0; firstIndex--){
                int result = second.getDigit(secondIndex) * first.getDigit(firstIndex) + total[firstIndex + 1];
                total[firstIndex] = result / 10;
                total[firstIndex + 1] = result % 10;
            }

            String formattedString = "";
            for(int num: total){
                formattedString = formattedString + num;
            }
            if(total[0] == 0){formattedString = formattedString.substring(1);}

            int rightZeros = second.getLength() - 1 - secondIndex;
            for(int i = 0; i < rightZeros; i++){
                formattedString = formattedString + "0";
            }

            steps.add(new MultiplicationStep(stepNumber++, 0, rightZeros, 
                0, formattedString, new BigNaturalNumber(formattedString)));
        }
        return steps;
    }

    // Formats the supplied rows and product without rerunning the multiplication.
    @Override
    public String formatTrace(ArrayList<MultiplicationStep> steps, BigNaturalNumber product){
        StringBuilder trace = new StringBuilder();
        for(MultiplicationStep step : steps) {
            trace.append(" k").append(step.getStepNumber())
                .append(": ").append(step.getFormattedString())
                .append(" (Pad: ").append(step.getPaddingDirection())
                .append(", L:").append(step.getLeftZeros())
                .append(", R:").append(step.getRightZeros()).append(")\n");
        }
        return trace.append("  Result: ").append(product).toString();
    }

    @Override
    public AbstractMultiplier clone() {
        return new GradeSchoolMultiplier(getEngineId(), getEngineName(), getMaxDigitLimit());
    }
}
