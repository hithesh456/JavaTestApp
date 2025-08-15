public class SimpleInterest {
    public double calculateSimpleInterest(double principal, double rate, int time) {
        rate = rate / 100; // Convert rate to decimal
        double simpleInterest = principal * rate * time;
        return simpleInterest;
    }
}
