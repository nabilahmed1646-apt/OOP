
class Car {

    String owner;
    String brandName;
    String serialNumber;
    double fuel;

    void start() {
        System.out.println("Car is Starting");
    }

    void stop() {
        System.out.println("Car is Stopping");
    }

    void checkFuel() {
        System.out.println("Current Fuel: " + fuel + " Liters");
    }

    void displayInfo() {
        System.out.println("Owner: " + owner);
        System.out.println("Brand: " + brandName);
        System.out.println("Serial Number: " + serialNumber);
        System.out.println("Fuel: " + fuel + " Liters");
    }
}

public class Car{

    public static void main(String[] args) {

        Car car1 = new Car();

        car1.owner = "Nabil";
        car1.brandName = "Toyota";
        car1.serialNumber = "TY12345";
        car1.fuel = 40.5;

        car1.displayInfo();

        System.out.println();

        car1.start();
        car1.checkFuel();
        car1.stop();
    }
}

