import java.util.Scanner;

public class ReverseString {
    public static String reverse(String str) {
        if (str.isEmpty()) {
            return str;
        }
        return reverse(str.substring(1)) + str.charAt(0);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a string to reverse:");
        String input = scanner.nextLine();
        String reversedString = reverse(input);
        System.out.println("Original String: " + input);
        System.out.println("Reversed String: " + reversedString);
        scanner.close();
    }
}