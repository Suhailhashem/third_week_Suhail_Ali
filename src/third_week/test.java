
package third_week;

public class test {
        public static void main(String[] args) {
        Car car1 = new Car("38 AB 123", "Toyota Corolla", 20, 50);

        car1.checkStatus();

        System.out.println("------------------");

        System.out.println("Driving 120 km...");
        car1.drive(120);
        car1.checkStatus();

        System.out.println("------------------");

        System.out.println("Trying to drive 200 km...");
        car1.drive(200);

        System.out.println("------------------");

        car1.refuel(60);
        car1.checkStatus();

        System.out.println("------------------");

        System.out.println("Driving 320 km...");
        car1.drive(320);
        car1.checkStatus();

        System.out.println(car1);
    }
}

