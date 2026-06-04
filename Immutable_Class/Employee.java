package Immutable_Class;

public class Employee {
    private final String Name;
    private final int EmpId;
    private final String Branch;

    public Employee(String name,int id,String branch){
        this.Name = name;
        this.EmpId = id;
        this.Branch = branch;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "Name='" + Name + '\'' +
                ", EmpId=" + EmpId +
                ", Branch='" + Branch + '\'' +
                '}';
    }
}
