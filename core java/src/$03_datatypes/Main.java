package $03_datatypes;

public class Main {
    public static void main(String[] args) {
//        Integer
//        --> byte , short , int , long

        // ***** By default java consider everynumber is takes an integer

        byte b = 127;   // --> it takes 1 byte , range is -2^7 to 2^7 - 1
        short s = 32000; // --> it takes 2 byte , range is -2 ^ 15 to 2^15 - 1
        int i = 298320_432;  // --> it takes 4 byte , range is -2 ^ 31 to 2^31 - 1
        long l = 1294390844235634L;  // --> it takes 8 byte , range is -2^63 to 2^63 - 1

//        Decimal numbers
        // --> float , double
        // **** By default java consider double as every decimal

        float f = 12.4325F;   // takes 4 byte
        double d = 43214.432868;   // takes 8 byte

        // Character
//        java supports unicode
        char grade = 'A';    // takes 2 bytes

//        Boolean
        // --> either true or false
        boolean isTrue = true;   //takes 1 byte


//        let us print each variables
        System.out.println("Integer Types");
        System.out.println();
        System.out.println("Byte : "+b);
        System.out.println("Short : " + s);
        System.out.println("Integer : " + i);
        System.out.println("Long : " + l);

        System.out.println();

        System.out.println("Decimal Types");
        System.out.println();
        System.out.println("Float : " + f);
        System.out.println("Double : " + d);

        System.out.println();

        System.out.println("Character type");
        System.out.println();
        System.out.println("Character : " + grade);

        System.out.println();

        System.out.println("Boolean type");
        System.out.println();
        System.out.println("Boolean : " + isTrue);
    }
}
