package $05_operators.$02_relational;

public class Main {
    public static void main(String[] args) {
//        relational operators
        int a = 12;
        int b = 15;

        int num = 15;

        System.out.println(a > b);  // true
        System.out.println(a < b); // false

        System.out.println(b >= num); // true (greater than or equal)
        System.out.println(b <= num);

        System.out.println(b == a);
        System.out.println(a != b);
    }
}
