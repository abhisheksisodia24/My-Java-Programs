import java.util.Scanner;

class Animal {
    String species;

    public Animal(String species) {
        this.species = species;
    }

    public void eat() {
        System.out.println(species + " is eating.");
    }
}

class Dog extends Animal {
    public Dog() {
        super("Dog");
    }

    public void bark() {
        System.out.println(species + " is barking.");
    }
}

public class InheritanceAnimal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String action = scanner.nextLine();

        Dog myDog = new Dog();

        if (action.equalsIgnoreCase("eat")) {
            myDog.eat();
        } else {
            myDog.bark();
        }
        scanner.close();
    }
}