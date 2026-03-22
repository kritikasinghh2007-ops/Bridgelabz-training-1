import java.util.Scanner;
public class JobExecution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- Background Job Execution ---");
            System.out.println("1. Start Data Backup Job");
            System.out.println("2. Start Report Generation Job");
            System.out.println("3. Start Email Sending Job");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    Runnable backupJob = () -> {
                        System.out.println("Data Backup started...");
                        try {
                            Thread.sleep(2000); // simulate time
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        System.out.println("Data Backup completed!");
                    };
                    new Thread(backupJob).start();
                    break;

                case 2:
                    Runnable reportJob = () -> {
                        System.out.println("Report Generation started...");
                        try {
                            Thread.sleep(3000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        System.out.println("Report Generation completed!");
                    };
                    new Thread(reportJob).start();
                    break;

                case 3:
                    Runnable emailJob = () -> {
                        System.out.println("Email Sending started...");
                        try {
                            Thread.sleep(1500);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        System.out.println("Email Sending completed!");
                    };
                    new Thread(emailJob).start();
                    break;

                case 4:
                    System.out.println("Exiting Background Job Execution...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);
    }
}