package $08_oops.$02_statics;

class Human {
    static int population;
    final static int eyes = 2;

    static {
        population = 0;
        System.out.println("Static block executed only once");
    }

    Human() {
        System.out.println("Constructor called");
        Human.population += 1;
    }

    void greet() {
        System.out.println("This is human");
        System.out.println("Every human have " + eyes + " eyes");
    }
}


public class Main {
    public static void main(String[] args) {
        Human obj1 = new Human();
        Human obj2 = new Human();
        Human obj3 = new Human();

        obj1.greet();

        System.out.println("Total Humans : "+Human.population);

    }
}
