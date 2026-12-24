public class Main {
    public static void main(String[] args) {

        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2022, false);
        Truck truck = new Truck("Volvo", 2019, 15.5, 3);

        Driver driver1 = new Driver("Abzal", "KZ12345");
        Driver driver2 = new Driver("Dias", "KZ67890");

        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.displayDriverInfo();

            System.out.println();
        }
    }
}   