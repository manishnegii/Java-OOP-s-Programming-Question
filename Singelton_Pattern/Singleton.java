package Singelton_Pattern;

public class Singleton {
    private static Singleton instance;
    private static int count = 0;

    private Singleton() {
    }

    public static synchronized Singleton getInstance(){
        if(instance == null) {
            instance = new Singleton();
            count++;
            System.out.println("Object Created");
        }
        return instance;
    }
}
