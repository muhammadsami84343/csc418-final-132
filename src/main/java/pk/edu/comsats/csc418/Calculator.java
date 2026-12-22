package pk.edu.comsats.csc418;

public class Calculator {

    // Personal formula for FA23-BSE-132 (N = 132)
    static final int K = 8; // (N mod 9) + 2
    static final int C = 2; // N mod 13

    public long score(int x) {
        return (long) x * K + C + 1;
    }

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }
}
