import java.util.Scanner;

class Employee {
    Scanner input = new Scanner(System.in);
    public String employeeID;
    protected String department;
    private double salary;

    Employee() {
        System.out.println("\nEnter employee details:");
        System.out.print("Employee ID: ");
        employeeID = input.next();
        System.out.print("Department: ");
        department = input.next();
        System.out.print("Salary: ");
        salary = input.nextDouble();
    }

    public void modifySalary() {
        System.out.print("Enter new salary: ");
        salary = input.nextDouble();
        System.out.println("Updated Salary: " + salary);
    }

    public void displayEmployee() {
        System.out.println("\nEmployee Details:");
        System.out.println("Employee ID: " + employeeID + ", Department: " + department + ", Salary: " + salary);
    }
}

class Manager extends Employee {
    String team;

    Manager() {
        System.out.print("Enter team name: ");
        team = input.next();
    }

    public void displayManager() {
        System.out.println("\nManager Details:");
        System.out.println("Employee ID: " + employeeID + ", Department: " + department + ", Team: " + team);
    }

    public static void main(String[] args) {
        Manager m = new Manager();
        m.displayEmployee();
        m.modifySalary();
        m.displayManager();
    }
}
