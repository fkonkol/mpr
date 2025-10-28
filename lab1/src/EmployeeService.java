import models.Employee;
import models.JobTitle;

import java.util.*;

public class EmployeeService {

    private Set<Employee> employees = new HashSet<>();

    public void addEmployee(Employee e) throws EmailAlreadyExistsException {
        if (e == null) {
            throw new IllegalArgumentException("Employee invalid");
        }

        if (!(employees.add(e))) {
            throw new EmailAlreadyExistsException("Employee with given email already exists");
        }
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public List<Employee> getEmployeesByCompanyLike(String company) {
        List<Employee> filteredEmployees = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getCompanyName().toLowerCase().contains(company.toLowerCase())) {
                filteredEmployees.add(e);
            }
        }
        return filteredEmployees;
    }

    public List<Employee> listEmployeesAlphabetically() {
        List<Employee> sortedEmployees = new ArrayList<>(employees);
        sortedEmployees.sort(Comparator.comparing(Employee::getLastName));
        return sortedEmployees;
    }

    public Map<JobTitle, Integer> countEmployeesByJobTitle() {
        Map<JobTitle, Integer> counts = new HashMap<>();

        for (Employee e : employees) {
            JobTitle jobTitle = e.getJobTitle();

            if (counts.containsKey(jobTitle)) {
                counts.put(jobTitle, counts.get(jobTitle) + 1);
            } else {
                counts.put(jobTitle, 1);
            }
        }

        return counts;
    }

    public double calculateAverageEmployeeSalary() {
        if (employees.isEmpty()) {
            return 0;
        }

        double salarySum = 0;

        for (Employee e : employees) {
            salarySum += e.getSalary();
        }

        return Math.round(salarySum / employees.size() * 100.0) / 100.0;
    }

    public Optional<Employee> getHighestPaidEmployee() {
        if (employees.isEmpty()) {
            return Optional.empty();
        }

        Employee highestPaidEmployee = null;
        double maxSalary = Double.MIN_VALUE;

        for (Employee e : employees) {
            if (e.getSalary() > maxSalary) {
                maxSalary = e.getSalary();
                highestPaidEmployee = e;
            }
        }

        return Optional.ofNullable(highestPaidEmployee);
    }
}
