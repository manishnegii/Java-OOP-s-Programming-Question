package Composition_Class;

import java.util.*;

class Books {

    // Member variables of this class
    public String title;
    public String author;

    // Constructor of this class
    Books(String title, String author)
    {

        // This keyword refers top current instance
        this.title = title;
        this.author = author;
    }
}

class Library {

    // Reference to refer to list of books.
    private final List<Books> books;

    // Constructor of this class
    Library(List<Books> books)
    {

        // This keyword refers to current instance itself
        this.books = books;
    }

    // Method of this class
    // Getting the list of books
    public List<Books> getListOfBooksInLibrary()
    {
        return books;
    }
}

