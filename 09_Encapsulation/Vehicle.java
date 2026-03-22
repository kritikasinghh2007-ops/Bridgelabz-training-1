import java.util.Scanner;
abstract class Vehicle {
    private String vehicleNumber;
    private String type;
    private double rentalRate;
    public Vehicle(String vehicleNumber, String type, double rentalRate) {
        this.vehicleNumber = vehicleNumber;
        this.type = type;
        this.rentalRate = rentalRate;
    }
    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getRentalRate() { return rentalRate; }
    public void setRentalRate(double rentalRate) { this.rentalRate = rentalRate; }
    public abstract double calculateRentalCost(int days);
    public void displayDetails(int days) {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Type: " + type);
        System.out.println("Rental Rate per day: " + rentalRate);
        System.out.println("Rental Cost for " + days + " days: " + calculateRentalCost(days));
    }
}
interface Insurable {
    double calculateInsurance();
    void getInsuranceDetails();
}
class Car extends Vehicle implements Insurable {
    private String policyNumber; 
    public Car(String vehicleNumber, double rentalRate, String policyNumber) {
        super(vehicleNumber, "Car", rentalRate);
        this.policyNumber = policyNumber;
    }
    @Override
    public double calculateRentalCost(int days) {
        return getRentalRate() * days;
    }
    @Override
    public double calculateInsurance() {
        return getRentalRate() * 0.15;
    }
    @Override
    public void getInsuranceDetails() {
        System.out.println("Insurance Policy Number: " + policyNumber);
        System.out.println("Insurance Cost: " + calculateInsurance());
    }
}
class Bike extends Vehicle implements Insurable {
    private String policyNumber;
    public Bike(String vehicleNumber, double rentalRate, String policyNumber) {
        super(vehicleNumber, "Bike", rentalRate);
        this.policyNumber = policyNumber;
    }
    @Override
    public double calculateRentalCost(int days) {
        return getRentalRate() * days;
    }
    @Override
    public double calculateInsurance() {
        return getRentalRate() * 0.10; 
    }
    @Override
    public void getInsuranceDetails() {
        System.out.println("Insurance Policy Number: " + policyNumber);
        System.out.println("Insurance Cost: " + calculateInsurance());
    }
}
class Truck extends Vehicle implements Insurable {
    private String policyNumber;
    public Truck(String vehicleNumber, double rentalRate, String policyNumber) {
        super(vehicleNumber, "Truck", rentalRate);
        this.policyNumber = policyNumber;
    }
    @Override
    public double calculateRentalCost(int days) {
        return getRentalRate() * days * 1.2; 
    }
    @Override
    public double calculateInsurance() {
        return getRentalRate() * 0.25; 
    }
    @Override
    public void getInsuranceDetails() {
        System.out.println("Insurance Policy Number: " + policyNumber);
        System.out.println("Insurance Cost: " + calculateInsurance());
    }
}
public class VehicleRentalSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Vehicle> vehicles = new ArrayList<>();
        System.out.print("Enter number of vehicles: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Vehicle " + (i + 1));
            System.out.print("Enter Vehicle Number: ");
            String number = sc.nextLine();
            System.out.print("Enter Rental Rate per day: ");
            double rate = sc.nextDouble();
            sc.nextLine();
            System.out.print("Enter Policy Number: ");
            String policy = sc.nextLine();
            System.out.print("Enter Type (C=Car, B=Bike, T=Truck): ");
            char type = sc.next().charAt(0);
            sc.nextLine();

            if (type == 'C' || type == 'c') {
                vehicles.add(new Car(number, rate, policy));
            } else if (type == 'B' || type == 'b') {
                vehicles.add(new Bike(number, rate, policy));
            } else {
                vehicles.add(new Truck(number, rate, policy));
            }
        }
        System.out.print("\nEnter number of rental days: ");
        int days = sc.nextInt();
        System.out.println("\n--- Vehicle Rental Details ---");
        for (Vehicle v : vehicles) {
            v.displayDetails(days);
            if (v instanceof Insurable) {
                ((Insurable) v).getInsuranceDetails();
            }
            System.out.println("-----------------------------");
        }
    }
}