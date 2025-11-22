import java.util.Scanner;

public class StringLengthAndJoinInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first string:");
        String str1 = scanner.nextLine();

        System.out.println("Enter the second string:");
        String str2 = scanner.nextLine();

        int length1 = str1.length();
        int length2 = str2.length();
        System.out.println("\nLength of String 1: " + length1);
        System.out.println("Length of String 2: " + length2);

        String joinedString = str1.concat(" ").concat(str2);
        System.out.println("Joined String: " + joinedString);

        scanner.close();
    }
}