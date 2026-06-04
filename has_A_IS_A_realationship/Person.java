package has_A_IS_A_realationship;

public class Person {
    private String Name;
    private String Age;

    public Person(String name, String age ){
        this.Name=name;
        this.Age=age;
    }

    void displayInfo(){
        System.out.println("Name: "+Name+" Age: "+Age);
    }
}
class Doctor extends Person{
    String specialization;
    public Doctor(String name, String age){
        super(name,age);
    }

    public void DoctorInfo(){
        displayInfo();
        System.out.println("Specialization: "+specialization);
    }
}

class Patient extends Person{
    String disease;
    public Patient(String name, String age){
        super(name,age);
    }

    void patientInfo(){
        displayInfo();
        System.out.println("Disease: "+disease);
    }
}