package UpCasting_DownCasting;

public class Main {
    public static void main(String[] args){
        Vehicle v = new Car();
        v.getMileage();
        if(v instanceof Car){
            Car c = (Car) v;
        }
    }
}
