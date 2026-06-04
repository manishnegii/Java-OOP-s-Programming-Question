package Class_Relationship_Aggregation;

import java.util.List;

public class Employee {
    private final int employeeId;
    private final String employeeName;

    public Employee(int empId, String empName){
        this.employeeId=empId;
        this.employeeName=empName;
    }

    public String toString(){
        return "EmployeeId: "+employeeId+ " Employee Name: "+employeeName;
    }
}

class EmpDepartment{
    private final String departmentName;
    private final List<Employee> employees;

    public EmpDepartment(String departmentName, List<Employee> employees){
        this.departmentName=departmentName;
        this.employees=employees;
    }

    public void getDepartmentName(){
        System.out.println(departmentName);
    }
    public void viewEmployees(){
        for(Employee emp: employees){
            System.out.println(emp);
        }
    }
}

