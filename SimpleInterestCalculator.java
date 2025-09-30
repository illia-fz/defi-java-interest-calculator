// SimpleInterestCalculator.java
// Java class for calculating compound interest
public class SimpleInterestCalculator {
    public static double calculate(double principal, double rate, int years) {
        return principal * Math.pow(1 + rate, years);
    }

    public static void main(String[] args) {
        double principal = 100.0;
        double rate = 0.05;
        int years = 3;
        double future = calculate(principal, rate, years);
        System.out.println("Future value: " + future);
    }
}
