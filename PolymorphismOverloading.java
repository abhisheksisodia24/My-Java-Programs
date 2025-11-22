import java.util.Scanner;

class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }
}

public class PolymorphismOverloading {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int type = scanner.nextInt();
        Calculator calc = new Calculator();

        if (type == 1) {
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            System.out.println("Sum (int): " + calc.add(x, y));
        } else {
            double x = scanner.nextDouble();
            double y = scanner.nextDouble();
            System.out.println("Sum (double): " + calc.add(x, y));
        }
        scanner.close();
    }
}