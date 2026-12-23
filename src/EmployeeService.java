

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeService {

    private List<Employee> employees = new ArrayList<>();
    private final String FILE_NAME = "employees.txt";

    // Constructor
    public EmployeeService() {
        loadEmployees();
    }

    // Add Employee
    public void addEmployee(Employee employee) {

        if (searchEmployee(employee.getId()) != null) {
            System.out.println("Employee ID already exists!");
            return;
        }

        employees.add(employee);
        saveEmployees();

        System.out.println("Employee added successfully!");
    }

    // View All Employees
    public void viewEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        System.out.println("\n----- Employee List -----");

        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }

    // Search Employee
    public Employee searchEmployee(int id) {

        for (Employee emp : employees) {

            if (emp.getId() == id) {
                return emp;
            }
        }

        return null;
    }

    // Update Employee
    public void updateEmployee(int id, String name,
                               String department, double salary) {

        Employee emp = searchEmployee(id);

        if (emp != null) {

            emp.setName(name);
            emp.setDepartment(department);
            emp.setSalary(salary);

            saveEmployees();

            System.out.println("Employee updated successfully!");

        } else {
            System.out.println("Employee not found!");
        }
    }

    // Delete Employee
    public void deleteEmployee(int id) {

        Employee emp = searchEmployee(id);

        if (emp != null) {

            employees.remove(emp);
            saveEmployees();

            System.out.println("Employee deleted successfully!");

        } else {
            System.out.println("Employee not found!");
        }
    }

    // Save Employees in Text File
    private void saveEmployees() {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Employee emp : employees) {

                writer.write(
                        emp.getId() + "|" +
                                emp.getName() + "|" +
                                emp.getDepartment() + "|" +
                                emp.getSalary()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving employees: " + e.getMessage());
        }
    }

    // Load Employees from Text File
    private void loadEmployees() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 4) {

                    try {
                        int id = Integer.parseInt(data[0]);
                        String name = data[1];
                        String department = data[2];
                        double salary = Double.parseDouble(data[3]);

                        employees.add(
                                new Employee(id, name, department, salary)
                        );

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid employee record skipped.");
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading employees: " + e.getMessage());
        }
    }
}

