package app;

import engine.AbstractMultiplier;
import enums.ExecutionPolicy;
import io.FileIO;
import model.Operand;
import system.MultiplicationSystem;
import system.Query;

import java.nio.file.Paths;
import java.util.ArrayList;

public class BigMultiplicationApp {
    public static void main(String[] args) {

        FileIO fileIO = new FileIO();
        //I need to use relative path but the FileIO requires string path. So this is my solution.
        String enginesFilePath = Paths.get("engines.csv").toFile().toString();
        String operandsFilePath = Paths.get("operands.csv").toFile().toString();

        ArrayList<AbstractMultiplier> engines = fileIO.loadMultipliers(enginesFilePath);
        ArrayList<Operand> operands = fileIO.loadOperands(operandsFilePath);

        //Phase 1
        MultiplicationSystem multiplicationSystem = new MultiplicationSystem(operands, engines, null);

        multiplicationSystem.printSystemInformation();
        multiplicationSystem.executeCommonOperations();

        Query query = new Query(multiplicationSystem.getRecords());
        query.executeQueries();

        //Phase 2
        int groupNumber = 23;

        int ruleNumber = ((groupNumber - 1) % 5) + 1;
        ExecutionPolicy policy = switch (ruleNumber) {
            case 1 -> ExecutionPolicy.STEP_BUDGET_LIMIT;
            case 2 -> ExecutionPolicy.ZERO_PADDING_CAP;
            case 3 -> ExecutionPolicy.CATEGORY_RESTRICTION;
            case 4 -> ExecutionPolicy.SINGLE_DIGIT_BLOCK_THRESHOLD;
            case 5 -> ExecutionPolicy.AUTO_DUAL_VERIFICATION;
            default -> null;
        };

        MultiplicationSystem groupSpecificMultiplicationSystem = new system.MultiplicationSystem(operands, engines, policy);
        groupSpecificMultiplicationSystem.executeGroupSpecificRule(groupNumber);

    }
}
