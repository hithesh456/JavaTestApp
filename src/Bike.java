public class Bike implements Vehicle {

    @Override
    public void start() {
        System.out.println("Bike kick started...");
    }
    @Override
    public void acceleration() {
        System.out.println("Accelerated...");

    }
    @Override
    public void stop() {
        System.out.println("Bike stopped");
    }
}
