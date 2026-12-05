package io;

import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.File;
import java.util.ArrayList;

import adt.BigNaturalNumber;
import engine.AbstractMultiplier;
import engine.GradeSchoolMultiplier;
import engine.SlidingBlockMultiplier;
import enums.*;
import model.Operand;

public class FileIO {

    public ArrayList<Operand> loadOperands(String filePath){
        ArrayList<Operand> operands = new ArrayList<>();
        File file = new File(filePath);
        try (Scanner scanner = new Scanner(file)) {
            if (scanner.hasNextLine()){
                String firstLine = scanner.nextLine().trim();
                if (!firstLine.startsWith("operand_id")&&!firstLine.isEmpty()){
                    Operand op =parseOperandLine(firstLine);
                    if(op !=null){
                        operands.add(op);
                    }
                }
            }
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (!line.isEmpty()) {
                    Operand op = parseOperandLine(line);
                    if (op != null) {
                        operands.add(op);
                    }
                }
            }
        } catch (FileNotFoundException e) {
                System.out.println("File not found: " + e.getMessage());
            }
        return operands;
    }
    private Operand parseOperandLine(String line) {
        String[] parts =line.split(",");
        if (parts.length < 4) {
            return null; // Invalid line
        }
        int operandID =Integer.parseInt(parts[0].trim());
        String operandName =parts[1].trim();
        SizeCategory sizeCategory =SizeCategory.valueOf(parts[2].trim().toUpperCase());
        BigNaturalNumber number =new BigNaturalNumber(parts[3].trim());
        return new Operand(operandID, operandName, sizeCategory, number);
    }
    public ArrayList<AbstractMultiplier> loadMultipliers(String filePath) {
        ArrayList<AbstractMultiplier> engines = new ArrayList<>();
        File file = new File(filePath);
        try (Scanner scanner = new Scanner(file)) {
            if (scanner.hasNextLine()) {
                String firstLine = scanner.nextLine().trim();
                if (!firstLine.startsWith("engine_id") && !firstLine.isEmpty()) {
                    AbstractMultiplier engine = parseEngineLine(firstLine);
                    if (engine != null) {
                        engines.add(engine);
                    }
                }
            }
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (!line.isEmpty()) {
                    AbstractMultiplier engine = parseEngineLine(line);
                    if (engine != null) {
                        engines.add(engine);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
        return engines;
    }
    private AbstractMultiplier parseEngineLine(String line) {
        String[] parts = line.split(",");
        if (parts.length < 4) {
            return null; // Invalid line
        }
        int engineID = Integer.parseInt(parts[0].trim());
        String engineName = parts[1].trim();
        AlgorithmType algorithmType = AlgorithmType.valueOf(parts[2].trim().toUpperCase());
        int maxDigitLimit = Integer.parseInt(parts[3].trim());
        switch (algorithmType) {
            case SLIDING_BLOCK: // Multiplier constructors are not done for now I assumed the constructers parameters are (int engineID, String engineName, int maxDigitLimit)
                return new SlidingBlockMultiplier(engineID, engineName, maxDigitLimit);
            case GRADE_SCHOOL:
                return new GradeSchoolMultiplier(engineID, engineName, maxDigitLimit);
            default:
                throw new IllegalArgumentException("Invalid algorithm type: " + algorithmType);
        }
    }
}
