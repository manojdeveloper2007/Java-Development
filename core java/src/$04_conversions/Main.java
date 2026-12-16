package $04_conversions;

public class Main {
    public static void main(String[] args) {
//        type conversions --> implicit conversion
        byte num1 = 124;
        int num2 = num1;

        System.out.println("Here "+num1+" is assigned to num2 which is integer");

//        type casting --> explicit conversion
        float pi = 3.14f;
        int num3 = (int)pi;   // beause int contains only the range of the numbers,but float is bigger range than int
        // here it lose decimal point data
        System.out.println(num3);

//        type promotions
        byte a = 20;
        byte b = 50;
        int result = a * b;   // byte * byte = byte , but it cross byte range,so java promotes to integer
        System.out.println(result);
    }
}
