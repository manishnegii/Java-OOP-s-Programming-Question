package Composition_Class;

import java.util.List;

public class Main {
    public static void main(String[] args){


/*
        Books b1 = new Books("Thinking in Java","Bruce Eckel");
        Books b2 = new Books("Java:The Complete Reference","Herbert");

        List<Books> book = new ArrayList<>();
        book.add(b1);
        book.add(b2);

        Library library = new Library(book);
        book = library.getListOfBooksInLibrary();

        for(Books bk : book){
            System.out.println("Title:"+bk.title+" Author:"+bk.author);
        }
*/


/*        List<Car> car = List.of(new Car("BMW",230),
                                new Car("Ford",250));

        for(Car cars: car){
            cars.startCar();
        }
*/


        var order = new Order(1);
        order.addItem("Speaker",2,5000);
        double totalItem = order.getTotalItem();
        System.out.println("Total item: "+totalItem);
        order.orderDetails();


        // var item = new ShoppingCart();
        // item.addItem("123srt4q68",4);
        // item.ViewCart();


    }
}
