package $07_loops;

public class Main {
    public static void main(String[] args) {
//        for loops
        for (int i = 0; i < 5; i++) {
            System.out.println("Hello world !");
        }

//        while loops
        int i = 0;
        while (i < 5) {
            System.out.println("World Hello");
            i++;
        }

//        do while loops
        int j = 5;
        do {
            System.out.println("Atleast once");
            j--;
        }while(j < 4);
    }
}
