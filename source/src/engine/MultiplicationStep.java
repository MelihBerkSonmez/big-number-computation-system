package engine;

import adt.BigNaturalNumber;
import enums.PaddingDirection;

// Stores one intermediate row as display text and as a numeric value.
public class MultiplicationStep {

    private final int stepNumber; 
    private final int leftZeros;
    private final int rightZeros;
    private final PaddingDirection paddingDirection;
    private final int singleDigitBlockCount;
    private final String formattedString;
    private final BigNaturalNumber value;

    public MultiplicationStep(int stepNumber, int leftZeros, int rightZeros, int singleDigitBlockCount, String formattedString, BigNaturalNumber value){
        // Determine the direction from the padding counts supplied by the multiplier.
        if(leftZeros > 0 && rightZeros > 0){this.paddingDirection = PaddingDirection.BOTH_SIDES;}
        else if(leftZeros > 0 && rightZeros == 0){this.paddingDirection = PaddingDirection.LEFT_ONLY;}
        else if(rightZeros > 0 && leftZeros == 0){this.paddingDirection = PaddingDirection.RIGHT_ONLY;}
        else if(leftZeros == 0 && rightZeros == 0){this.paddingDirection = PaddingDirection.NONE;}
        else{throw new IllegalArgumentException("Padding zero counts cannot be negative.");}

        this.stepNumber = stepNumber;
        this.leftZeros = leftZeros;
        this.rightZeros = rightZeros;
        this.singleDigitBlockCount = singleDigitBlockCount;
        this.formattedString = formattedString;
        this.value = value;
    }

    public int getStepNumber(){return stepNumber;}
    public int getLeftZeros(){return leftZeros;}
    public int getRightZeros(){return rightZeros;}
    public PaddingDirection getPaddingDirection(){return paddingDirection;}
    public int getSingleDigitBlockCount(){return singleDigitBlockCount;}
    public String getFormattedString(){return formattedString;}
    public BigNaturalNumber getValue(){return value;}
}
