package engine;

import adt.BigNaturalNumber;

import java.util.ArrayList;

// Returns the formatted intermediate rows and final product.
public interface IStepTraceable {
    String formatTrace(ArrayList<MultiplicationStep> steps, BigNaturalNumber product);
}