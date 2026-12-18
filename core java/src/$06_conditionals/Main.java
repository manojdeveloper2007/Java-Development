package $06_conditionals;

public class Main {
    public static void main(String[] args) {
//        grade check
        int mark = 98;

        if (mark >= 80) {
            System.out.println("Grade : A");
        }
        else if (mark >= 60) {
            System.out.println("Grade : B");
        }
        else if (mark >= 40) {
            System.out.println("Grade : C");
        }
        else{
            System.out.println("Fail");
        }
        char grade = 'C';
        //    using switch

        switch (grade) {
            case 'A':
                System.out.println("Mark is above 90");
                break;
            case 'C':
                System.out.println("Fail");
                break;
            default:
                System.out.println("Invalid grade");
        }

    }
}
