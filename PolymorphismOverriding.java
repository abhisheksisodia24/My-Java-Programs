import java.util.Scanner;

class Parent {
    public void show() {
        System.out.println("Parent's show method.");
    }
}

class Child extends Parent {
    @Override
    public void show() {
        System.out.println("Child's show method.");
    }
}

public class PolymorphismOverriding {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String choice = scanner.nextLine();

        Parent obj;

        if (choice.equalsIgnoreCase("parent")) {
            obj = new Parent();
        } else {
            obj = new Child();
        }

        obj.show(); // Method call determined at runtime
        scanner.close();
    }
}