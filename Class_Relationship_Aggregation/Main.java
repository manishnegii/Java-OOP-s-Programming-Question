package Class_Relationship_Aggregation;

import java.util.ArrayList;
import java.util.List;

public class Main {

//    public static void main(String[] args){
//        var s1= new Student(1,"Gaurav");
//        var s2 = new Student(2,"Mohit");
//        var s3 = new Student(3,"Pankaj");
//        var s4 = new Student(4,"Kavyansh");
//
//        List<Student> CSE_std = new ArrayList<>();
//        CSE_std.add(s1);
//        CSE_std.add(s3);
//
//        List<Student> EE_Std = new ArrayList<>();
//        EE_Std.add(s2);
//
//        List<Student> ME_Std = new ArrayList<>();
//        ME_Std.add(s4);
//
//        Department CSE = new Department("CSE",CSE_std);
//        Department EE = new Department("EE",EE_Std);
//        Department ME = new Department("ME",ME_Std);
//
//        CSE.viewStudents();
//
//        List<Department> dpt = new ArrayList<>();
//        dpt.add(CSE);
//        dpt.add(ME);
//        dpt.add(EE);
//        displayDepartment(CSE);
//        displayDepartment(ME);
//        displayDepartment(EE);
//
//    }
//static void displayDepartment(Department dpt){
//    System.out.println("Department: "+dpt.getStudents());
////    for(Student std: dpt.getStudents()){
////        System.out.println(std.getStudentId()+ " "+std.getStudentName());
////    }
//    }

    public static void main(String[] args){

        Employee e1 = new Employee(1,"SpongBob");
        Employee e2 = new Employee(2,"Patrick");
        Employee e3 = new Employee(3,"Goku");
        Employee e4 = new Employee(4,"Vegeta");
        Employee e5 = new Employee(5,"Kirliin");

    List<Employee> IT_emp = new ArrayList<>();
    IT_emp.add(e1);
    IT_emp.add(e3);
    IT_emp.add(e5);

    List<Employee> SALES_emp = new ArrayList<>();
    SALES_emp.add(e2);
    SALES_emp.add(e4);

    EmpDepartment dpt = new EmpDepartment("IT DEPARTMENT",IT_emp);
    EmpDepartment dpt2 = new EmpDepartment("SALES DEPARTMENT",SALES_emp);
    dpt.getDepartmentName();
    dpt.viewEmployees();

    dpt2.getDepartmentName();
    dpt2.viewEmployees();

    }


//    public static void main(String[] args){
//    Process p1 = new Process("p-201","Auth-Service");
//    Process p2 = new Process("p-202","Login-service");
//    Process p3 = new Process("p-203","Order-service");
//
//    p1.start();
//    p2.start();
//    p3.start();
//
//    p1.assigntoServer("s-101");
//
//    Server s1 = new Server("s-101","Server-1");
//
//    s1.attachProcess(p1);
//    s1.attachProcess(p2);
//    s1.attachProcess(p3);
//
//    s1.listProcess();
//
//    System.out.println("De-attaching Process:");
//
//    s1.detachProcess(p3);
//
//    s1.listProcess();



//    }
}
