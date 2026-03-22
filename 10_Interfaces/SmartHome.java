interface SmartDevice {
    void turnOn();
    void turnOff();
}
class Lights implements SmartDevice {
    public void turnOn() {
        System.out.println("Lights are ON.");
    }
    public void turnOff() {
        System.out.println("Lights are OFF.");
    }
}
class AC implements SmartDevice {
    public void turnOn() {
        System.out.println("Air Conditioner is ON.");
    }
    public void turnOff() {
        System.out.println("Air Conditioner is OFF.");
    }
}
class TV implements SmartDevice {
    public void turnOn() {
        System.out.println("Television is ON.");
    }
    public void turnOff() {
        System.out.println("Television is OFF.");
    }
}
import java.util.Scanner;
public class SmartHome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SmartDevice lights = new Lights();
        SmartDevice ac = new AC();
        SmartDevice tv = new TV();

        int choice;
        do {
            System.out.println("\n--- Smart Device Control ---");
            System.out.println("1. Control Lights");
            System.out.println("2. Control AC");
            System.out.println("3. Control TV");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("1. Turn ON Lights\n2. Turn OFF Lights");
                    int l = sc.nextInt();
                    if (l == 1) lights.turnOn();
                    else lights.turnOff();
                    break;

                case 2:
                    System.out.println("1. Turn ON AC\n2. Turn OFF AC");
                    int a = sc.nextInt();
                    if (a == 1) ac.turnOn();
                    else ac.turnOff();
                    break;

                case 3:
                    System.out.println("1. Turn ON TV\n2. Turn OFF TV");
                    int t = sc.nextInt();
                    if (t == 1) tv.turnOn();
                    else tv.turnOff();
                    break;

                case 4:
                    System.out.println("Exiting Smart Home Control...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);
    }
}