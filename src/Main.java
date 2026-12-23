

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeService service = new EmployeeService();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("     EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.println("================================");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                choice = 0;
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.print("Enter Employee ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = Double.parseDouble(sc.nextLine());

                    if (id <= 0 || salary < 0 ||
                            name.isBlank() || department.isBlank() ||
                            name.contains("|") || department.contains("|")) {
                        System.out.println("Invalid employee details!");
                        break;
                    }

                    Employee emp = new Employee(
                            id, name, department, salary
                    );

                    service.addEmployee(emp);

                    break;

                case 2:

                    service.viewEmployees();

                    break;

                case 3:

                    System.out.print("Enter Employee ID to Search: ");
                    int searchId = Integer.parseInt(sc.nextLine());

                    Employee found = service.searchEmployee(searchId);

                    if (found != null) {
                        System.out.println("\nEmployee Found:");
                        System.out.println(found);
                    } else {
                        System.out.println("Employee not found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Employee ID to Update: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    if (service.searchEmployee(updateId) == null) {
                        System.out.println("Employee not found!");
                        break;
                    }

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Department: ");
                    String newDepartment = sc.nextLine();

                    System.out.print("Enter New Salary: ");
                    double newSalary = Double.parseDouble(sc.nextLine());

                    if (newName.isBlank() ||
                            newDepartment.isBlank() ||
                            newName.contains("|") ||
                            newDepartment.contains("|") ||
                            newSalary < 0) {
                        System.out.println("Invalid employee details!");
                        break;
                    }

                    service.updateEmployee(
                            updateId,
                            newName,
                            newDepartment,
                            newSalary
                    );

                    break;

                case 5:

                    System.out.print("Enter Employee ID to Delete: ");
                    int deleteId = Integer.parseInt(sc.nextLine());

                    service.deleteEmployee(deleteId);

                    break;

                case 6:

                    System.out.println("Thank you for using Employee Management System!");

                    break;

                default:

                    System.out.println("Invalid choice! Please try again.");

            }

        } while (choice != 6);

        sc.close();
    }
}
