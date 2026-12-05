package model;

import adt.BigNaturalNumber;
import enums.SizeCategory;

public class Operand {
    private final int operandID;
    private final String operandName;
    private final SizeCategory sizeCategory;
    private final BigNaturalNumber number;
    
    public Operand(int operandID, String operandName, SizeCategory sizeCategory, BigNaturalNumber number) {
        if (operandName == null || operandName.isEmpty()) {
            throw new IllegalArgumentException("Operand name cannot be null or empty.");
        }
        if (sizeCategory == null) {
            throw new IllegalArgumentException("Size category cannot be null.");
        }
        if (number == null) {
            throw new IllegalArgumentException("BigNaturalNumber cannot be null.");
        }
        this.operandID = operandID;
        this.operandName = operandName;
        this.sizeCategory = sizeCategory;
        this.number = new BigNaturalNumber(number); // deep copy of the number
    }
    public Operand(Operand other){
        if(other==null){
            throw new IllegalArgumentException("Other operand cannot be null.");
        }
        this.operandID =other.operandID;
        this.operandName = other.operandName;
        this.sizeCategory =other.sizeCategory;
        this.number = new BigNaturalNumber(other.number); // deep copy
    }
    // Getters
    public int getOperandID() {
        return operandID;
    }
    public String getOperandName() {
        return operandName;
    }
    public SizeCategory getSizeCategory() {
        return sizeCategory;
    }
    public BigNaturalNumber getNumber() {
        return new BigNaturalNumber(number); // return a deep copy of the number
    }
    @Override 
    public String toString(){
        return "Operand ID: " + operandID + ", Name: " + operandName + ", Size Category: " + sizeCategory + ", Number: " + number;
    }
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Operand other = (Operand) obj;
        return (operandID == other.operandID &&
               operandName.equals(other.operandName) &&
               sizeCategory == other.sizeCategory &&
               number.equals(other.number));
    }
}
