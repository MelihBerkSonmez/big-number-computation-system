package scr;
import java.util.ArrayList;

public interface IStepTraceable {

    String formatTrace(ArrayList<MultiplicationStep> steps, BigNaturalNumber product);
}