
package third_week;

public class Car {
    
    private String plateNumber;
    private String model;
    private double mileage;
    private double fuelLevel;
    private double tankCapacity;

    public Car(String plateNumber, String model,
               double fuelLevel, double tankCapacity) {

        this.plateNumber = plateNumber;
        this.model = model;
        this.mileage = 0;
        this.fuelLevel = fuelLevel;
        this.tankCapacity = tankCapacity;
    }

    public void drive(double km) {

        if (km > 0 && fuelLevel - (0.1 * km) >= 0) {
            fuelLevel = fuelLevel - (0.1 * km);
            mileage = mileage + km;
        } else {
            System.out.println("Not enough fuel!");
        }
    }

    public void refuel(double amount) {

        if (fuelLevel + amount > tankCapacity) {
            System.out.println("Tank is full, extra fuel discarded");
            System.out.println("Refueling " + (tankCapacity - fuelLevel));
            fuelLevel = tankCapacity;
        } else {
            System.out.println("Refueling " + amount + " liters");
            fuelLevel = fuelLevel + amount;
        }
    }

    public void checkStatus() {

        if (fuelLevel / tankCapacity < 0.1) {
            System.out.println("Low fuel warning");
        }

        System.out.println("Current mileage: " + mileage);
        System.out.println("Current fuel level: " + fuelLevel);
        System.out.println("Car: " + plateNumber + ", model: " + model);
    }

    @Override
    public String toString() {
        return "Car: " + plateNumber
                + ", model: " + model
                + ", mileage: " + mileage
                + ", fuelLevel: " + fuelLevel
                + ", tankCapacity: " + tankCapacity;
    }
}