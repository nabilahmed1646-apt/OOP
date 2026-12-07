class Employee {
    public String name;
    public int id;
    public String department;

    Employee(String name, int id, String department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }

    public double calculatePay() {
        return 0;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Department: " + department);
    }
}

class FullTimeEmployee extends Employee {
    public double fixedSalary;

    FullTimeEmployee(String name, int id, String department, double fixedSalary) {
        super(name, id, department);
        this.fixedSalary = fixedSalary;
    }

    @Override
    public double calculatePay() {
        return fixedSalary;
    }
}

class PartTimeEmployee extends Employee {
    public double hourlyRate;
    public int hoursWorked;

    PartTimeEmployee(String name, int id, String department, double hourlyRate, int hoursWorked) {
        super(name, id, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }
}

class ContractEmployee extends Employee {
    public String projectName;
    public double contractAmount;

    ContractEmployee(String name, int id, String department, String projectName, double contractAmount) {
        super(name, id, department);
        this.projectName = projectName;
        this.contractAmount = contractAmount;
    }

    @Override
    public double calculatePay() {
        return contractAmount;
    }
}

public class Problem08a {
    public static void main(String[] args) {
        Employee[] employees = {
            new FullTimeEmployee("Karim", 1, "CSE", 50000),
            new PartTimeEmployee("Rahim", 2, "EEE", 300, 80),
            new ContractEmployee("Nila", 3, "IT", "Website Redesign", 75000)
        };

        for (Employee e : employees) {
            e.display();
            System.out.println("Pay: " + e.calculatePay());
            System.out.println("------------------------");
        }
    }
}

