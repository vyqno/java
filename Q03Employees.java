public class Q03Employees {
    static abstract class Employee {
        static int count;
        final String name;
        final double baseSalary;
        Employee(String name, double baseSalary) {
            this.name = name;
            this.baseSalary = baseSalary;
            count++;
        }
        abstract double calculateSalary();
        void display() { System.out.println(name + ": " + calculateSalary()); }
    }
    static class Manager extends Employee {
        Manager(String name, double salary) { super(name, salary); }
        @Override double calculateSalary() { return baseSalary * 1.20; }
    }
    static class Developer extends Employee {
        Developer(String name, double salary) { super(name, salary); }
        @Override double calculateSalary() { return baseSalary * 1.10; }
    }
    public static void main(String[] args) {
        Employee[] employees = {new Manager("Asha", 50000), new Developer("Ravi", 50000)};
        for (Employee employee : employees) employee.display();
        System.out.println("Employees created: " + Employee.count);
    }
}
