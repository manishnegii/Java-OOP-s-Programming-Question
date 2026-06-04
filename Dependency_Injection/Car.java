package Dependency_Injection;

class Car{
    private Engine engine;

    public Car(Engine engine){
        this.engine = engine;
    }

    public void Start(){
        System.out.println("Car is running");
        engine.Start();
    }
}