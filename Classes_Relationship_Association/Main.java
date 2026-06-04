package Classes_Relationship_Association;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
      var emp1 = new Employee("Manish","13456tyu");
      var emp2 = new Employee("Rajat","3456234rty");
      var emp3 = new Employee("Deependra","78905363vbn");

      List<Employee> It_Emp = new ArrayList<>();
      It_Emp.add(emp1);
      It_Emp.add(emp2);
      It_Emp.add(emp3);

      var SBI = new Bank("SBI");

      SBI.setEmployee(It_Emp);
        for (Employee employee : SBI.getEmployees()) {
            System.out.println(employee);
        }


    }
}
