package $08_oops.$01_constructors;

import java.util.function.BiPredicate;

class Book {
    private int bookId;
    private String bookName;
    private String author;

    private int[] arr;

//    constructor overloading
    public Book() {
//        chaining
        this(0 , "None","None");
    }

    public Book(int id ,String name , String author) {
        System.out.println("constructor called...");
        this.bookId = id;
        this.bookName = name;
        this.author = author;
        arr = new int[5];
    }
}

//Singleton class --> allow only one object to create
class Singleton {

    private static Singleton instance;

    private Singleton() {

    }

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}

public class Main {
    public static void main(String[] args) {
        Book obj = new Book();

//        singleton

        Singleton single1 = Singleton.getInstance();
        Singleton single2 = Singleton.getInstance();

//        both are point to same object in heap
        System.out.println(single1 + " " + single2 + " " + single1.equals(single2));

    }
}
