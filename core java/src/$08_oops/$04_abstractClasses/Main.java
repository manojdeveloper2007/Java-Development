package $08_oops.$04_abstractClasses;

abstract class Employee {
    int id;
    String name;

    Employee(int id , String name) {
        this.name = name;
        this.id = id;
    }

    abstract void calculateSalary();

    void displayDetails() {
        System.out.println("Employee ID : "+this.id);
        System.out.println("Name : "+this.name);
    }
}

class FullTimeEmployee extends Employee {

    FullTimeEmployee(int id , String name) {
        super(id,name);
    }

    @Override
    void calculateSalary() {
        System.out.println("Full time employee salary : 80000$");
    }
}

class PartTimeEmpployee extends Employee {

    PartTimeEmpployee(int id , String name) {
        super(id , name);
    }

    @Override
    void calculateSalary() {
        System.out.println("Salary : 40000$");
    }
}

public class Main {
    public static void main(String[] args) {
        Employee emp1 = new FullTimeEmployee(12,"Manoj");
        Employee emp2 = new PartTimeEmpployee(20,"Sanjay");
        emp1.displayDetails();
        emp1.calculateSalary();

        emp2.calculateSalary();
        emp2.displayDetails();
    }
}
