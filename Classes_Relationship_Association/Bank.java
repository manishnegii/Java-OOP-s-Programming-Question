package Classes_Relationship_Association;

import java.util.List;

public class Bank {
    private String bankName;
    private List<Employee> employees;

    public Bank(String BankName){
        this.bankName = BankName;
    }

    public void setEmployee(List<Employee> employee){
        employees = employee;
    }

    public List<Employee> getEmployees(){
        return this.employees;
    }
}

class Employee{
    private String Name;
    private String Emp_id;

    public Employee(String name, String emp_id){
        this.Name = name;
        this.Emp_id = emp_id;
    }

    public String getName(){
        return Name;
    }

    public String getEmp_id(){
        return Emp_id;
    }

    @Override
    public String toString() {
        return "Name: "+ Name +" Employee Id: "+ Emp_id;
    }
}
