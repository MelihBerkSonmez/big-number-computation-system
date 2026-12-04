package src;

public class BigNaturalNumber {
    private final int[] digits;
    public BigNaturalNumber(String stringDigits){
        if (stringDigits==null || stringDigits.isEmpty()){
            throw new IllegalArgumentException("Number string can not be empty or null.");
        }
        for (int i=0;i<stringDigits.length();i++){
            char ch =stringDigits.charAt(i);
            if(ch<'0' ||ch>'9'){ //Checking for digits
                throw new IllegalArgumentException("Invalid character.");
            }
        }
        // Removing leading zeros
        int firstDigit =0; //Locating the first Non-zero digit (or the last digit if all are zero)
        while(firstDigit <stringDigits.length()-1 && stringDigits.charAt(firstDigit)=='0'){
            firstDigit++;
        }
        int len =stringDigits.length()-firstDigit; //Calculating the length of the number
        this.digits = new int[len];
        for (int i=0;i<len;i++){
            this.digits[i] = stringDigits.charAt(firstDigit+i) - '0'; //Converting char to int(-'0' to get the integer value)
        }
    }
    public BigNaturalNumber(int[] rawDigits){
        if (rawDigits==null || rawDigits.length==0){
            throw new IllegalArgumentException("Number array can not be empty or null.");
        }
        for (int digit : rawDigits){
            if (digit<0 || digit>9){ //Checking for valid digits
                throw new IllegalArgumentException("Invalid digit in the array.");
            }
        }
        int firstDigit =0; 
        while(firstDigit <rawDigits.length-1 && rawDigits[firstDigit]==0){
            firstDigit++;
        }
        int len =rawDigits.length-firstDigit; 
        this.digits = new int[len];
        for (int i=0;i<len;i++){
            this.digits[i] = rawDigits[firstDigit+i]; //Copying the digits to the new array
        }
    }
    public BigNaturalNumber (BigNaturalNumber other){ //Creating a deep copy of the other BigNaturalNumber
        if (other==null){
            throw new IllegalArgumentException("Other number can not be null.");
        }
        this.digits = new int[other.digits.length];
        for (int i=0;i<other.digits.length;i++){
            this.digits[i] = other.digits[i]; 
        }
    }
    public int getLength(){
        return this.digits.length;
    }
    public int getDigit(int index){
        if (index<0 || index>=this.digits.length){
            throw new IndexOutOfBoundsException("Index out of bounds.");
        }
        return this.digits[index];
    }
    public int[] toArray(){
        int[] copy = new int[this.digits.length];
        for (int i=0;i<this.digits.length;i++){
            copy[i] = this.digits[i]; 
        }
        return copy;
    }
    public BigNaturalNumber add(BigNaturalNumber other){
        if (other==null){
            throw new IllegalArgumentException("Other number can not be null.");
        }
        int i=this.digits.length-1;
        int j=other.digits.length-1;
        int maxLength = Math.max(this.digits.length, other.digits.length); 
        int[] resultDigits = new int[maxLength + 1]; // +1 for possible carry
        int carry = 0;
        int k=maxLength-1;
        while(i>=0 || j>=0 || carry>0){
            int digit1 = (i>=0) ? this.digits[i] : 0; 
            int digit2 = (j>=0) ? other.digits[j] : 0; 
            int sum = digit1 + digit2 + carry; 
            resultDigits[k+1] = sum % 10; // Storing the last digit of the sum
            carry = sum / 10; // Calculating the carry for the next iteration
            i--;
            j--;
            k--;
        }
        return new BigNaturalNumber(resultDigits);
    }
    public int compareTo(BigNaturalNumber other){
        if (other==null){
            throw new IllegalArgumentException("Other number can not be null.");
        }
        if (this.digits.length > other.digits.length){ // Comparing the lengths of the numbers
            return 1; // This number is greater
        } else if (this.digits.length < other.digits.length){
            return -1; // This number is smaller
        } else {
            for (int i=0;i<this.digits.length;i++){ //Comparing digit by digit from the most significant to the least significant
                if (this.digits[i] > other.digits[i]){
                    return 1; // This number is greater
                } else if (this.digits[i] < other.digits[i]){
                    return -1; // This number is smaller
                }
            }
            return 0; // Both numbers are equal
        }
    }
    @Override 
    public boolean equals(Object obj){
        if (this==obj){
            return true; // Same reference
        }
        if (obj ==null || getClass() != obj.getClass()){
            return false; // Null or different class
        }
        BigNaturalNumber other = (BigNaturalNumber) obj; //Downcasting to BigNaturalNumber
        if (this.digits.length != other.digits.length){
            return false; // Different lengths
        }
        for (int i=0;i<this.digits.length;i++){
            if (this.digits[i] != other.digits[i]){
                return false; // Different digits
            }
        }
        return true; // All digits are equal
    }
    @Override
    public String toString(){
        String result = "";
        for (int digit : this.digits){
            result += digit; // Concatenating each digit to the result string
        }
        return result;
    }
}
