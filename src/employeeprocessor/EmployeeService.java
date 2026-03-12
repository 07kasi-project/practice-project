package employeeprocessor;

import java.util.*;

public class EmployeeService {
    private Map<Integer, Employee> employeeMap = new HashMap<>();
    private Set<Integer> EmployeeSet = new HashSet<>();

    public void addEmployee(int id, String name, double salary) throws IllegalArgumentException {
        if (EmployeeSet.contains(id)) {
            throw new IllegalArgumentException("Duplicate Employee ID: " + id);
        }
        if (salary < 0) {
            throw new IllegalArgumentException("Salary must be non-negative.");
        }

        Employee emp = new Employee(id, name, salary);
        employeeMap.put(id, emp);
        EmployeeSet.add(id);
    }

    public Collection<Employee> getAllEmployees() {
        return employeeMap.values();
    }
}

