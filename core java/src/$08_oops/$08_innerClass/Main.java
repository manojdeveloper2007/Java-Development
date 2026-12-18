package $08_oops.$08_innerClass;

class Outer {
    static class Inner {
        public void greet() {
            System.out.println("Inner class");
        }
    }
    public void greet() {
        System.out.println("Outer class");
    }

    class NonInner {
        public void greet() {
            System.out.println("Non static inner class");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Outer outer = new Outer();
        outer.greet();

        Outer.Inner inner = new Outer.Inner();
        inner.greet();

        Outer.NonInner noninner = outer.new NonInner();
        noninner.greet();
    }
}
