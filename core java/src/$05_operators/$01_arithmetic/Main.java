package $05_operators.$01_arithmetic;

public class Main {
    public static void main(String[] args) {
//        Arithmetic operators --> +,-,*,/,%
        int num1 = 12;
        int num2 = 6;

        int result1 = num1 + num2;   // addition
        int result2 = num1 - num2;   // subtraction
        int result3 = num1 * num2;   // multiplication
        int result4 = num1 / num2;   // division
        int result5 = num1 % num2;   // modulus

//        increment and decrement
        num1++;   // post increment
        ++num2;   // pre increment
        System.out.println(num1);
        System.out.println(num2);

        // when i assign ,it will behave differently
        int post_increment = num1++;
        int pre_increment = ++num2;

        System.out.println(post_increment);
        System.out.println(pre_increment);
    }
}
