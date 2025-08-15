public class VehicleOperation {
    public static void main(String[] args) {
        Vehicle v1 = new ToyotaCar();
        v1.start();
        v1.acceleration();
        v1.stop();

        Vehicle v2 = new Bike();
        v2.start();
        v2.acceleration();
        v2.stop();
    }
}
