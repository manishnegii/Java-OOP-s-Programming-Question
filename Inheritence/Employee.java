package Inheritence;

public class Employee {
    private int Id;
    private String Name;
    public double Salary;

    public Employee(int id, String name, double salary) {
        this.Id = id;
        this.Name = name;
        this.Salary = salary;
    }

    public double calculateSalary(double salary) {
        return salary * 0.5;
    }
}

// public class Manager extends Employee{ //Error: Only one public class
    class Manager extends Employee{

    private double Bonus;
    public Manager(int id, String name, double salary,double bonus) {
        super(id, name, salary);
        this.Bonus = bonus;
    }
    @Override
    public double calculateSalary(double bonus){
         return Salary += bonus;
    }
}



