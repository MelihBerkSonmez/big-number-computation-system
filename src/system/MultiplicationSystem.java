package system;

import adt.BigNaturalNumber;
import engine.*;
import enums.*;
import model.*;

import java.util.ArrayList;

public class MultiplicationSystem {
    private ArrayList<Operand> operands;
    private ArrayList<AbstractMultiplier> engines;
    private ArrayList<ComputationRecord> records;
    private ExecutionPolicy executionPolicy;
    private SizeCategory restrictedCategory; //only for RestrictedCategory rule

    public MultiplicationSystem(ArrayList<Operand> operands, ArrayList<AbstractMultiplier> engines, ExecutionPolicy executionPolicy) {

        this.operands = cloneOperands(operands);
        this.engines = cloneEngines(engines);
        this.records = new ArrayList<>(); //initialize here
        this.executionPolicy = executionPolicy;
    }

    //Need a getter for records
    public ArrayList<ComputationRecord> getRecords() {
        return new ArrayList<>(records); //shallow copy is fine for the query
    }

    public void printSystemInformation() {
        //operands
        int totalOperands = 0, totalSmall = 0, totalMedium = 0, totalLarge = 0;
        for (Operand operand : operands) {
            if (operand == null) {continue;}

            switch (operand.getSizeCategory()) {
                case SMALL -> totalSmall++;
                case MEDIUM -> totalMedium++;
                case LARGE -> totalLarge++;
            }

            totalOperands++;
        }

        //engines
        int totalEngines = 0, totalSlidingBlock = 0, totalGradeSchool = 0;
        for (AbstractMultiplier engine : engines) {
            if (engine == null) {continue;}

            if (engine.getAlgorithmType() == AlgorithmType.SLIDING_BLOCK) {
                totalSlidingBlock++;
            } else if (engine.getAlgorithmType() == AlgorithmType.GRADE_SCHOOL) {
                totalGradeSchool++;
            }

            totalEngines++;
        }

        System.out.println("========== SYSTEM INFORMATION ==========");
        System.out.printf("Operands: %d (SMALL: %d, MEDIUM: %d, LARGE: %d)%n", totalOperands, totalSmall, totalMedium, totalLarge);
        System.out.printf("Engines: %d (SLIDING_BLOCK: %d, GRADE_SCHOOL: %d)%n", totalEngines, totalSlidingBlock, totalGradeSchool);

    }

    /**
     * Performs the common multiplication and verification operations
     * on the predetermined operands and engines. Then prints the results.
     */
    public void executeCommonOperations() {

        System.out.println("========== COMMON OPERATIONS ==========");

        MultiplicationResult m1 = runOperation("M1", 201, 101, 102);
        MultiplicationResult m2 = runOperation("M2", 201, 102, 101);
        MultiplicationResult m3 = runOperation("M3", 205, 103, 104);
        MultiplicationResult m4 = runOperation("M4", 202, 105, 106);
        MultiplicationResult m5 = runOperation("M5", 204, 105, 106);
        MultiplicationResult m6 = runOperation("M6", 201, 105, 106);
        MultiplicationResult m7 = runOperation("M7", 203, 101, 999);

        // M1 trace (formatted)
        if (m1.isSuccess()) {
            ComputationRecord record = m1.getRecord();
            System.out.println("--- M1 SLIDING BLOCK TRACE (" + m1.getRecord().getFirstOperand().getNumber() + " x " + m1.getRecord().getSecondOperand().getNumber() + ") ---");
            System.out.println(record.getEngine().formatTrace(record.getSteps(), record.getComputedProduct()));
        }

        printVerification("V1", m4, m5);
        printVerification("V2", m1, m3);

    }

    private MultiplicationResult runOperation(String label, int engineId, int firstId, int secondId) {
        MultiplicationResult result = multiply(engineId, firstId, secondId);

        System.out.println(label + ": " + result);

        return result;
    }

    private AbstractMultiplier getEngineFromID(int engineId) {
        for (AbstractMultiplier engine : engines) {
            if (engine != null && engine.getEngineId() == engineId) {
                return engine;
            }
        }

        return null; //should not happen
    }

    private Operand getOperandFromID(int operandID) {
        for (Operand operand : operands) {
            if (operand != null && operand.getOperandID() == operandID) {
                return operand;
            }
        }

        return null; //should not happen
    }

    private ComputationRecord getRecordFromID(int recordID) {
        for (ComputationRecord record : records) {
            if (record != null && record.getRecordId() == recordID) {
                return record;
            }
        }

        return null; //should not happen
    }

    public MultiplicationResult multiply(int engineId, int firstId, int secondId) {
        AbstractMultiplier engine = getEngineFromID(engineId);
        if (engine == null) {
            return MultiplicationResult.failure(FailureReason.ENGINE_NOT_FOUND);
        }

        Operand first = getOperandFromID(firstId);
        Operand second = getOperandFromID(secondId);
        if (first == null || second == null) {
            return MultiplicationResult.failure(FailureReason.OPERAND_NOT_FOUND);
        }

        BigNaturalNumber a = first.getNumber();
        BigNaturalNumber b = second.getNumber();
        if (a.getLength() + b.getLength() > engine.getMaxDigitLimit()) {
            return MultiplicationResult.failure(FailureReason.DIGIT_LIMIT_EXCEEDED);
        }

        ArrayList<MultiplicationStep> steps = engine.generateSteps(a, b);

        //Will work if executionPolicy is not null
        FailureReason policyFailure = checkPolicy(engine, first, second, steps);
        if (policyFailure != null) {
            return MultiplicationResult.failure(policyFailure);
        }

        BigNaturalNumber product = engine.sumSteps(steps);

        ComputationRecord record = new ComputationRecord(records.size() + 1, engine, first, second, product, steps);
        records.add(record);
        return MultiplicationResult.success(record);
    }

    private FailureReason checkPolicy(AbstractMultiplier engine, Operand first, Operand second, ArrayList<MultiplicationStep> steps) {
        if (executionPolicy == null) {
            return null;
        }

        switch (executionPolicy) {
            case CATEGORY_RESTRICTION:
                if (engine.getAlgorithmType() == AlgorithmType.GRADE_SCHOOL
                        && (first.getSizeCategory() == restrictedCategory
                        || second.getSizeCategory() == restrictedCategory))
                {
                    return FailureReason.CATEGORY_RESTRICTED;
                }
                break;
            default:
                break; //no implementation :)
        }

        return null;
    }

    public FailureReason verifyRecords(int recordId1, int recordId2) {
        ComputationRecord r1 = getRecordFromID(recordId1);
        ComputationRecord r2 = getRecordFromID(recordId2);
        if (r1 == null || r2 == null) {
            return FailureReason.RECORD_NOT_FOUND;
        }
        if (!r1.getComputedProduct().equals(r2.getComputedProduct())) {
            return FailureReason.RESULT_MISMATCH;
        }
        r1.markAsVerified();
        r2.markAsVerified();
        return null;
    }

    private void printVerification(String label, MultiplicationResult x, MultiplicationResult y) {
        int idX = x.isSuccess() ? x.getRecord().getRecordId() : 0;
        int idY = y.isSuccess() ? y.getRecord().getRecordId() : 0;

        FailureReason failure = verifyRecords(idX, idY);
        System.out.println(label + " (Record #" + idX + " vs Record #" + idY + "): "
                + (failure == null ? "SUCCESS | MATCH" : "FAILED | " + failure));
    }

    private static ArrayList<Operand> cloneOperands(ArrayList<Operand> source) {
        ArrayList<Operand> copy = new ArrayList<>();
        for (Operand operand : source) {
            if (operand != null) {
                copy.add(new Operand(operand));
            }
        }
        return copy;
    }

    private static ArrayList<AbstractMultiplier> cloneEngines(ArrayList<AbstractMultiplier> source) {
        ArrayList<AbstractMultiplier> copy = new ArrayList<>();
        for (AbstractMultiplier engine : source) {
            if (engine != null) {
                copy.add(engine.clone());
            }
        }
        return copy;
    }

    //And lastly group specific rule
    public void executeGroupSpecificRule(int group) {

        restrictedCategory = switch (group % 3) {
            case 0 -> SizeCategory.SMALL;
            case 1 -> SizeCategory.MEDIUM;
            default -> SizeCategory.LARGE;
        };

        // Restricted pair (A, B) and unrestricted pair (C, D) for this G % 3
        // They are from the table in section 4
        int a, b, c, d;
        switch (group % 3) {
            case 0:
                a = 101; b = 103; c = 103; d = 108;
                break;
            case 1:
                a = 103; b = 101; c = 101; d = 102;
                break;
            default:
                a = 105; b = 101; c = 101; d = 102;
                break;
        }

        System.out.println("========== GROUP-SPECIFIC RULE ==========");
        System.out.println("Group: " + group);
        System.out.println("Rule: " + executionPolicy);
        System.out.println("Parameter: " + restrictedCategory);

        runRestrictionOperation("R1", 204, a, b);
        runRestrictionOperation("R2", 202, a, b);
        runRestrictionOperation("R3", 204, c, d);
    }

    private void runRestrictionOperation(String label, int engineId, int firstId, int secondId) {
        MultiplicationResult result = multiply(engineId, firstId, secondId);
        Operand first = getOperandFromID(firstId);
        Operand second = getOperandFromID(secondId);

        System.out.println(label + ": Restricted: " + restrictedCategory
                + " | Categories: " + first.getSizeCategory() + " x " + second.getSizeCategory()
                + " | " + result);
    }
}
