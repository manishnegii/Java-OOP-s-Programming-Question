package UpCasting_DownCasting;

abstract class Vehicle {
    abstract int getMileage();
}

class Car extends Vehicle{
    @Override
    public int getMileage(){
        return 60;
    }
}

class Bike extends Vehicle{
    public int getMileage(){
        return 80;
    }
}
