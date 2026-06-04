package constructor_overloading;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main (String[] args){
        var Student = new Overloading(1,"Piccolo");
        System.out.println("First Constructor has done");
        var Student2 = new Overloading(2,"Robert",23);
        System.out.println("Second Constructor has done");

        List<Overloading> std = new ArrayList<>();
        std.add(Student);
        std.add(Student2);

        System.out.println(std);

    }
}
