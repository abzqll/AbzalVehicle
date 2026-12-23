public abstract class Vehicle {
    protected String brand;
    protected int year;

    private static class DriverAssignment {
        private Driver driver;
    }

    private final DriverAssignment assignment = new DriverAssignment();

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    void setDriver(Driver driver) {
        assignment.driver = driver;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }

    public void displayDriverInfo() {
        if (assignment.driver != null) {
            assignment.driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned");
        }
    }
}