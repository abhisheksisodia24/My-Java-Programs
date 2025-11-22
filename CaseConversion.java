import java.util.Scanner;

public class CaseConversion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a string:");
        String originalString = scanner.nextLine();

        String upperCase = originalString.toUpperCase();

        String lowerCase = originalString.toLowerCase();

        System.out.println("\nOriginal String: " + originalString);
        System.out.println("UPPER CASE: " + upperCase);
        System.out.println("lower case: " + lowerCase);

        scanner.close();
    }
}