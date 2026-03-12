package employeeprocessor;

import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeService service = new EmployeeService();
        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- Employee Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. List Employees");
            System.out.println("3. Calculate Bonuses");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Enter ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine(); // consume newline
                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Salary: ");
                        double salary = scanner.nextDouble();
                        service.addEmployee(id, name, salary);
                    } catch (Exception e) {
                        System.out.println("❌ Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    for (Employee emp : service.getAllEmployees()) {
                        System.out.println(emp);
                    }
                    break;
                case 3:
                    ExecutorService executor = Executors.newFixedThreadPool(3); // 3 threads
                    for (Employee emp : service.getAllEmployees()) {
                        executor.submit(new EmployeeBonusTask(emp));
                    }
                    executor.shutdown();

                    break;
                case 4:
                    exit = true;
                    break;
                default:
                    System.out.println("❗ Invalid choice.");
            }
        }
        Logger.log("Process is completed.");
        System.out.println("Exiting the application. Goodbye!");
        // Close the scanner to avoid resource leaks
        if (scanner != null)
        scanner.close();
    }
}
