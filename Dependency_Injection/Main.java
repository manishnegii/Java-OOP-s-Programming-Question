package Dependency_Injection;

public class Main {
    public static void main(String[] args){
        var engine = new PetrolEngine();
        var engine2 = new DisealEngine();

        var BMW = new Car(engine);
        BMW.Start();
    }
}
