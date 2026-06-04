package Polymorphic_Collections;

import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args){
      List<Shape> shape = new ArrayList<>();
      shape.add(new Circle(5));
      shape.add(new Rectangle(8,8));

      for(Shape s : shape){
          System.out.println(s.Measure());
      }
    }
}
