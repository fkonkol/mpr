import models.Employee;
import models.JobTitle;

import java.util.*;

public class  Main {

    private static EmployeeService employeeService = new EmployeeService();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Employee employee1 = new Employee("Jan", "Kowalski", "jan.kowalski@example.com", "FirmaX", JobTitle.PREZES);
        Employee employee2 = new Employee("Anna", "Nowak", "anna.nowak@example.com", "KrzakexPol sp. z o.o.", JobTitle.WICEPREZES);
        Employee employee3 = new Employee("Zbigniew", "Wodecki", "zbigniew.wodecki@example.com", "SpaceX", JobTitle.MANAGER);

        try {
            employeeService.addEmployee(employee3);
            System.out.println("✅ Dodano pracownika " + employee3);
            employeeService.addEmployee(employee1);
            System.out.println("✅ Dodano pracownika " + employee1);
            employeeService.addEmployee(employee2);
            System.out.println("✅ Dodano pracownika " + employee2);
        } catch (Exception e) {
            System.out.println("🚨" +  e.getMessage());
        }

        while (true) {
            System.out.println("");
            System.out.println("Co chcesz zrobic?");
            System.out.println("1) Zobacz liste pracowników");
            System.out.println("2) Dodaj pracownika");
            System.out.println("3) Szukaj pracowników po nazwie firmy");
            System.out.println("4) Prezentacja pracowników w kolejności alfabetycznej według nazwiska");
            System.out.println("5) Zliczanie liczby pracowników na każdym stanowisku");
            System.out.println("6) Obliczanie średniego wynagrodzenia w całej organizacji");
            System.out.println("7) Identyfikacja pracownika z najwyższym wynagrodzeniem");
            System.out.println("8) Zakoncz na dzisiaj");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Znak nowej linii po nextInt()

                switch (choice) {
                    case 1:
                        System.out.println("✅ Lista pracowników:");
                        for (Employee employee : employeeService.getAllEmployees()) {
                            System.out.println(employee);
                        }
                        break;
                    case 2:
                        System.out.println("Dodawanie pracownika! 👋");
                        addEmployee(scanner);
                        break;
                    case 3:
                        System.out.println("Szukanie pracowników!");
                        searchEmployeesByCompany(scanner);
                        break;
                    case 4:
                        System.out.println("✅ Lista pracowników alfabetyczna:");
                        for (Employee employee : employeeService.listEmployeesAlphabetically()) {
                            System.out.println(employee);
                        }
                        break;
                    case 5:
                        System.out.println("✅ Liczba pracowników na kazdym stanowisku:");
                        for (Map.Entry<JobTitle, Integer> entry : employeeService.countEmployeesByJobTitle().entrySet()) {
                            String jobTitle = entry.getKey().name();
                            Integer count = entry.getValue();

                            System.out.println("-> " + jobTitle + ": " + count);
                        }
                        break;
                    case 6:
                        double averageSalary = employeeService.calculateAverageEmployeeSalary();
                        System.out.print("✅ Srednie wynagrodzenie w organizacji: " + averageSalary + "\n");
                        break;
                    case 7:
                        Optional<Employee> employee = employeeService.getHighestPaidEmployee();

                        if (employee.isPresent()) {
                            System.out.println("✅ Pracownik z najwyzszym wynagrodzeniem:");
                            System.out.println(employee.get());
                            return;
                        }

                        System.out.println("⚠️ Aby znaleźć pracownika z najwyzszym wynagrodzeniem, najpierw dodaj pracowników");

                        break;
                    case 8:
                        System.out.println("Sesja zakonczona");
                        return;
                    default:
                        System.out.println("❌ Nieprawidłowa opcja. Wybierz numer od 1 do 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ Wprowadzono nieprawidłowe dane. Podaj liczbe od 1 do 3.");
                scanner.nextLine();
            }
        }
    }

    private static void addEmployee(Scanner scanner) {
        try {
            System.out.println("\nWprowadź dane nowego pracownika:");
            System.out.print("Imię: ");
            String firstName = scanner.nextLine();

            System.out.print("Nazwisko: ");
            String lastName = scanner.nextLine();

            System.out.print("Email: ");
            String email = scanner.nextLine();

            System.out.print("Nazwa firmy: ");
            String companyName = scanner.nextLine();

            System.out.print("Stanowisko (PREZES, WICEPREZES, MANAGER, PROGRAMISTA, STAZYSTA): ");
            String jobTitleStr = scanner.nextLine().toUpperCase();
            JobTitle jobTitle = JobTitle.valueOf(jobTitleStr);

            Employee newEmployee = new Employee(firstName, lastName, email, companyName, jobTitle);
            employeeService.addEmployee(newEmployee);
            System.out.println("✅ Pracownik został dodany do systemu.");

        } catch (EmailAlreadyExistsException e) {
            System.err.println("❌ " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("❌ Podano nieprawidłowe stanowisko lub puste dane. Spróbuj ponownie.");
        }
    }

    private static void searchEmployeesByCompany(Scanner scanner) {
        System.out.print("Wprowadź nazwe firmy: ");
        String companyQuery = scanner.nextLine();

        List<Employee> filteredEmployees = employeeService.getEmployeesByCompanyLike(companyQuery);

        if (filteredEmployees.isEmpty()) {
            System.out.println("🤷‍♂️ Nie znaleziono zadnych pracowników. (q=" + companyQuery + ")");
            return;
        }

        for (Employee employee : filteredEmployees) {
            System.out.println(employee);
        }
    }
}
