public class CarDetails {
    public static void main(String[] args) {
        Car car1 = new Car();
        car1.brand = "Toyota";
        car1.year = 2025;

        Car car2 = new Car();
        car2.brand = "Honda";
        car2.year = 2025;
        car1.displayInfo();
        car2.displayInfo();
    }
}