package day3;

abstract class Employee {
    private String name;
    private int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public abstract double calculateSalary();

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }
}

class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

public class sec1_2 {
    public static void main(String[] args) {
        Employee emp1 = new FullTimeEmployee("Alice", 101, 5000.0);
        Employee emp2 = new PartTimeEmployee("Bob", 102, 40, 25.0);

        displayEmployee(emp1);
        displayEmployee(emp2);
    }

    public static void displayEmployee(Employee emp) {
        System.out.println("ID: " + emp.getId() + 
                           " | Name: " + emp.getName() + 
                           " | Salary: $" + emp.calculateSalary());
    }
}