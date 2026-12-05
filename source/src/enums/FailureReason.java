package enums;

public enum FailureReason {
    ENGINE_NOT_FOUND("Engine Not Found"),
    OPERAND_NOT_FOUND("Operand Not Found"),
    DIGIT_LIMIT_EXCEEDED("Digit Limit Exceeded"),
    RECORD_NOT_FOUND("Record Not Found"),
    RESULT_MISMATCH("Result Mismatch"),
    STEP_BUDGET_EXCEEDED("Step Budget Exceeded"),
    ZERO_PADDING_CAP_EXCEEDED("Zero Padding Cap Exceeded"),
    CATEGORY_RESTRICTED("Category Restricted to Sliding Block"),
    SINGLE_DIGIT_BLOCK_THRESHOLD_EXCEEDED("Single-Digit Block Threshold Exceeded");

    private final String label;

    FailureReason(String label) { this.label = label; }

    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}