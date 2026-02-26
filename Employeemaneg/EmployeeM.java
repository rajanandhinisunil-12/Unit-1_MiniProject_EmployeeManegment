import java.util.Scanner;

abstract class Employee {
    private int id;
    private String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract double calculateSalary();

    void display() {
        System.out.println("Employee ID   : " + id);
        System.out.println("Employee Name : " + name);
        System.out.println("Salary        : " + calculateSalary());
        System.out.println("--------------------------");
    }
}

// Inheritance
class FullTimeEmployee extends Employee {
    private double salary;

    FullTimeEmployee(int id, String name, double salary) {
        super(id, name);
        this.salary = salary;
    }

    // Polymorphism
    double calculateSalary() {
        return salary;
    }
}

// Inheritance
class PartTimeEmployee extends Employee {
    private int hours;
    private double rate;

    PartTimeEmployee(int id, String name, int hours, double rate) {
        super(id, name);
        this.hours = hours;
        this.rate = rate;
    }

    // Polymorphism
    double calculateSalary() {
        return hours * rate;
    }
}

 class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of employees:");
        int n = sc.nextInt();

        Employee[] emp = new Employee[n]; // Polymorphism

        for (int i = 0; i < n; i++) {

            System.out.println("\nEmployee " + (i + 1));
            System.out.println("Enter employee type (1-Full Time, 2-Part Time):");
            int choice = sc.nextInt();

            System.out.println("Enter Employee ID:");
            int id = sc.nextInt();

            System.out.println("Enter Employee Name:");
            String name = sc.next();

            if (choice == 1) {
                System.out.println("Enter Monthly Salary:");
                double salary = sc.nextDouble();
                emp[i] = new FullTimeEmployee(id, name, salary);
            } else {
                System.out.println("Enter Working Hours:");
                int hours = sc.nextInt();
                System.out.println("Enter Rate Per Hour:");
                double rate = sc.nextDouble();
                emp[i] = new PartTimeEmployee(id, name, hours, rate);
            }
        }

        System.out.println("\n===== Employee Details =====");
        for (int i = 0; i < n; i++) {
            emp[i].display();
        }

        sc.close();
    }
}

