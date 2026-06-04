package Polymorphic_Collections;

public interface Measurable<T>{
    T Measure();

}

interface Shape extends Measurable<Double>{
    @Override
    Double Measure();
}
class Circle implements Shape {
    private final double radius;

    public Circle(double radius){
        this.radius = radius;
    }

    @Override
    public Double Measure() {
        return 3.14 * radius * radius;
    }
}

class Rectangle implements Shape{
    private final double length;
    private final double breadth;

    public Rectangle(double l, double b){
        this.length = l;
        this.breadth = b;
    }

    @Override
    public Double Measure() {
        return length * breadth;
    }
}