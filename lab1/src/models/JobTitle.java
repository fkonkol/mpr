package models;

public enum JobTitle {
    PREZES(25000),
    WICEPREZES(18000),
    MANAGER(12000),
    PROGRAMISTA(8000),
    STAZYSTA(3000);

    private final int salary;

    JobTitle(int salary) {
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }
}
