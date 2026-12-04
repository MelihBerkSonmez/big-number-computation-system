package scr;

import java.util.ArrayList;

public class MultiplicationSystem {
    //Manage ArrayList collections of
    //operands, polymorphic engines
    //(ArrayList<AbstractMultiplier>),
    //computation records, validations,
    //verifications, and group policies.

    //Note that I assume those methods exist, after
    // other group members submit their works, I'll modify accordingly
    private ArrayList<Operand> operands;
    private ArrayList<AbstractMultiplier> abstractMultipliers;
    private ExecutionPolicy executionPolicy;

    public void printSystemInformation() {
        //operands
        int totalOperands = 0, totalSmall = 0, totalMedium = 0, totalLarge = 0;
        for (Operand operand : operands) {
            //operand.getOperandSizeCategory();
            // check for SizeCategory.Small etc.
            // and modify the variables accordingly

            totalOperands++;
        }

        //engines
        int totalEngines = 0, totalSlidingBlock = 0, totalGradeSchool = 0;
        for (AbstractMultiplier abstractMultiplier : abstractMultipliers) {
            //get algorithm type, then check
            //modify the variables

            totalEngines++;
        }

        System.out.println("========== SYSTEM INFORMATION ==========");
        System.out.printf("Operands: %d (SMALL: %d, MEDIUM: %d, LARGE: %d)%n", totalOperands, totalSmall, totalMedium, totalLarge);
        System.out.printf("Engines: %d (SLIDING_BLOCK: %d, GRADE_SCHOOL: %d)%n", totalEngines, totalSlidingBlock, totalGradeSchool);

    }


}
