package src;
import java.util.ArrayList;
import src.enums.AlgorithmType;

public class GradeSchoolMultiplier extends AbstractMultiplier {

    public GradeSchoolMultiplier(int engineId, String engineName, int maxDigitLimit){
        super(engineId, engineName, AlgorithmType.GRADE_SCHOOL, maxDigitLimit);
    }

    @Override
    public BigNaturalNumber multiply(BigNaturalNumber first, BigNaturalNumber second){
        throw new UnsupportedOperationException("multiply is not implemented yet.");
    }

    protected ArrayList<MultiplicationStep> generateSteps(BigNaturalNumber first, BigNaturalNumber second){
        throw new UnsupportedOperationException("generateSteps is not implemented yet.");
    }

    @Override
    public String formatTrace(ArrayList<MultiplicationStep> steps, BigNaturalNumber product){
        throw new UnsupportedOperationException("formatTrace is not implemented yet.");
    }
}
