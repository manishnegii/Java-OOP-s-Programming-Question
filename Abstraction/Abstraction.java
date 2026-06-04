package Abstraction;

abstract class Abstraction {
    abstract long getMileage();
}

class Car extends Abstraction{
    long getMileage(){
        return 60;
    }
}

class Bike extends  Abstraction {
    long getMileage(){
        return 50;
    }
}

