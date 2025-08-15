public class CalculatorEx {
    public static void main(String[] args) {
        CalculatorService cs = new CalculatorService();
        int result = cs.add(5,6);
        System.out.println(result);
        int result1 = cs.substract(5,6);
        System.out.println(result1);
        int result2 = cs.multiplication(5,6);
        System.out.println(result2);
        double principal = 10000; // Principal amount
        double rate = 5.5; // Rate of interest in percentage
        int time = 2; // Time in years
        SimpleInterest si = new SimpleInterest();
        double simpleInterest = si.calculateSimpleInterest(principal, rate, time);
        System.out.println("Simple Interest: " + simpleInterest);
    }
}
