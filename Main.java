import java.util.*;

abstract class Employee {
    int id; String name;
    Employee(int id, String name) { this.id = id; this.name = name; }
    abstract double calculatePay();
}

class FullTimeEmployee extends Employee {
    double salary;
    FullTimeEmployee(int id, String name, double salary) {
        super(id, name); this.salary = salary;
    }
    double calculatePay() { return salary; }
}

class PartTimeEmployee extends Employee {
    int hours; double rate;
    PartTimeEmployee(int id, String name, int hours, double rate) {
        super(id, name); this.hours = hours; this.rate = rate;
    }
    double calculatePay() { return hours * rate; }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        HashMap<Integer, Employee> map = new HashMap<>();

        employees.add(new FullTimeEmployee(1, "Krishnaveni", 50000));
        employees.add(new FullTimeEmployee(2, "Lakshmi", 45000));
        employees.add(new PartTimeEmployee(3, "Anitha", 80, 300));
        employees.add(new PartTimeEmployee(4, "Priya", 60, 250));

        for (Employee e : employees) map.put(e.id, e);

        employees.sort(Comparator.comparingDouble(Employee::calculatePay));

        System.out.println("Payroll Summary (sorted by pay):");
        for (Employee e : employees) {
            System.out.println(e.id + " - " + e.name + " - Rs." + e.calculatePay());
        }

        System.out.println("\nSearch ID 1: " + map.get(1).name + " - Rs." + map.get(1).calculatePay());
    }
}
