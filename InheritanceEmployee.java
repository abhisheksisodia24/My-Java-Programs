import java.util.Scanner;

class Employee {
    int id;

    public Employee(int id) {
        this.id = id;
    }

    public void displayId() {
        System.out.println("Employee ID: " + id);
    }
}

class Manager extends Employee {
    public Manager(int id) {
        super(id);
    }

    public void manage() {
        System.out.println("Manager " + id + " is managing.");
    }
}

public class InheritanceEmployee {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int empId = scanner.nextInt();

        Manager mgr = new Manager(empId);
        mgr.displayId();
        mgr.manage();
        scanner.close();
    }
}