package p0;

import static org.tudalgo.algoutils.student.Student.crash;

/**
 * An iterative implementation of the {@link FibonacciCalculator} interface.
 */
public class IterativeFibonacciCalculator implements FibonacciCalculator {

    public IterativeFibonacciCalculator() {
        super();
    }

    @Override
    public int get(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Input must be greater than 0");
        }
        if (n == 1 || n == 2) {
            return 1;
        }
        int fibNMinus2 = 1;
        int fibNMinus1 = 1;
        int fibN = 0;
        for (int i = 3; i < n; i++) {
            fibN = fibNMinus1 + fibNMinus2;
            fibNMinus2 = fibNMinus1;
            fibNMinus1 = fibN;
        }
        return fibN;
    }
}
