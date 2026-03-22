interface Vehicle {
    void rent();
    void returnVehicle();
}
class Car implements Vehicle {
    public void rent() {
        System.out.println("Car has been rented.");
    }
    public void returnVehicle() {
        System.out.println("Car has been returned.");
    }
}
class Bike implements Vehicle {
    public void rent() {
        System.out.println("Bike has been rented.");
    }
    public void returnVehicle() {
        System.out.println("Bike has been returned.");
    }
}
class Bus implements Vehicle {
    public void rent() {
        System.out.println("Bus has been rented.");
    }
    public void returnVehicle() {
        System.out.println("Bus has been returned.");
    }
}
import java.util.Scanner;
public class Vehicle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vehicle car = new Car();
        Vehicle bike = new Bike();
        Vehicle bus = new Bus();

        int choice;
        do {
            System.out.println("\n--- Multi-Vehicle Rental System ---");
            System.out.println("1. Rent/Return Car");
            System.out.println("2. Rent/Return Bike");
            System.out.println("3. Rent/Return Bus");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("1. Rent Car\n2. Return Car");
                    int c = sc.nextInt();
                    if (c == 1) car.rent();
                    else car.returnVehicle();
                    break;

                case 2:
                    System.out.println("1. Rent Bike\n2. Return Bike");
                    int b = sc.nextInt();
                    if (b == 1) bike.rent();
                    else bike.returnVehicle();
                    break;

                case 3:
                    System.out.println("1. Rent Bus\n2. Return Bus");
                    int u = sc.nextInt();
                    if (u == 1) bus.rent();
                    else bus.returnVehicle();
                    break;

                case 4:
                    System.out.println("Exiting Vehicle Rental System...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);
    }
}