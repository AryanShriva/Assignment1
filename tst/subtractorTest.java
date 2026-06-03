package tst;

import src.subtractor;

public class subtractorTest {
    public static void main(String[] args) {
        subtractor s = new subtractor();

        // Test integer subtraction
        assert s.subtract(10, 4) == 6 : "Test 1 Failed";
        assert s.subtract(0, 5) == -5  : "Test 2 Failed";

        // Test double subtraction
        assert s.subtract(10.5, 4.5) == 6.0 : "Test 3 Failed";

        System.out.println("All subtractor tests passed!");
    }
}
