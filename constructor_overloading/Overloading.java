package constructor_overloading;

public class Overloading {
    private int Std_id;
    private String Name;
    private int Age;

    public Overloading(int id,String name) {
        this.Std_id = id;
        this.Name = name;
    }
    public Overloading(int id,String name,int age){
        this.Std_id = id;
        this.Name = name;
        this.Age = age;
    }

    @Override
    public String toString() {
        return  Std_id + "," + Name + "," + Age ;
    }
}
