public class ToyotaCar implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car started...");
    }

    @Override
    public void acceleration() {
        System.out.println("Accelerated...");
    }

    @Override
    public void stop() {
        System.out.println("Car stops");
    }
}
