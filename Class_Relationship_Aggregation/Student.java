package Class_Relationship_Aggregation;

import java.util.List;

public class Student {
    private final int studentId;
    private final String studentName;

    public Student(int studentId, String studentName){
        this.studentId=studentId;
        this.studentName=studentName;
    }

    public int getStudentId(){
        return studentId;
    }

    public String getStudentName(){
        return studentName;}

    public String toString(){
        return "Student Name: "+studentName+" Student ID: "+studentId;
    }
}

class Department{
    private final String deptName;
    private final List<Student> students;

    public Department(String deptName,List<Student> students){
        this.deptName=deptName;
        this.students=students;

    }
    public List<Student> getStudents(){
        return students;
    }

//    public void addStudent(Student student){
//        students.add(student);
//    }

    public void viewStudents(){
        for(Student std : students){
            System.out.println(std);
        }
    }
}

class Institute{
    private final String instituteName;
    private final List<Department> departments;

    public Institute(String instituteName,List<Department> departments){
        this.instituteName=instituteName;
        this.departments=departments;
    }

    public List<Department> getDepartments(){
        return departments;
    }

    



}