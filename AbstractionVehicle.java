import java.util.Scanner;

interface Vehicle {
    void start();

    void accelerate(int speed);
}

class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car started.");
    }

    @Override
    public void accelerate(int speed) {
        System.out.println("Car accelerating to " + speed + " km/h.");
    }
}

public class AbstractionVehicle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int speed = scanner.nextInt();

        Car myCar = new Car();
        myCar.start();
        myCar.accelerate(speed);
        scanner.close();
    }
}