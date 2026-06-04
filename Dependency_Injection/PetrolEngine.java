package Dependency_Injection;

public class PetrolEngine implements Engine {
    @Override
    public void Start() {
        System.out.println("Running on Petrol Engnie");
    }
}

class DisealEngine implements Engine {
    @Override
    public void Start(){
        System.out.println("Running on Diseal Engine");
    }
}
