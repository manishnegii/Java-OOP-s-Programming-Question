package Inheritence;

public class Main {
    public static void main(String[] args){
        var manager = new Manager(1,"Rohan",50000,0);
        manager.calculateSalary(3000);
        System.out.println(manager.Salary);
    }
}
