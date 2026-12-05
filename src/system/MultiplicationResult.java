package system;

import enums.*;
import model.ComputationRecord;

public class MultiplicationResult {
    private final ComputationRecord record;
    private final FailureReason failureReason;

    private MultiplicationResult(ComputationRecord record, FailureReason failureReason) {
        this.record = record;
        this.failureReason = failureReason;
    }

    public static MultiplicationResult success(ComputationRecord record) {
        if (record == null) throw new IllegalArgumentException("Record cannot be null.");

        return new MultiplicationResult(record, null);
    }

    public static MultiplicationResult failure(FailureReason reason) {
        if (reason == null) throw new IllegalArgumentException("Reason cannot be null.");

        return new MultiplicationResult(null, reason);
    }

    public boolean isSuccess() {return record != null;}
    public ComputationRecord getRecord() {return record;}
    public FailureReason getFailureReason() {return failureReason;}

    @Override
    public String toString() {
        return isSuccess() ? record.toString() : "FAILED | " + failureReason;
    }
}