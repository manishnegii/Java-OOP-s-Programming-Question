package Composition_Class;

public class Engine {
    private final int hp;

    public Engine(int hp){
        this.hp=hp;
    }
    public void Start(){
        System.out.println(" with "+hp+" HorsePower");
    }
}

class Car{
    private final String name;
    private final Engine engine; //has-a relationship

     public Car(String name,int hp){
         this.name = name;
        this.engine = new Engine(hp);
    }
    public void startCar(){
        System.out.print(name+" Started");
        engine.Start();
    }
}
