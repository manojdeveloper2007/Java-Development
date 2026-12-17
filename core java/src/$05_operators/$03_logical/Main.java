package $05_operators.$03_logical;

public class Main {
    public static void main(String[] args) {
//        logical operator --> compare multiple conditions
        int a = 12;
        int b = 20;

        boolean result = (a != b) && (b % 2 == 0);   // only both are true than true
        System.out.println(result);

        boolean result2 = a == b || a < 0;          // atleast one is true than output is true
        System.out.println(result);

        System.out.println(!(a != b));
    }
}
