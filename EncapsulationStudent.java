import java.util.Scanner;

class Student {
    private String name;
    private int age;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid age.");
        }
    }

    public int getAge() {
        return age;
    }
}

public class EncapsulationStudent {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student s = new Student();

        s.setName(scanner.nextLine());
        s.setAge(scanner.nextInt());

        System.out.println("Name: " + s.getName());
        System.out.println("Age: " + s.getAge());
        scanner.close();
    }
}