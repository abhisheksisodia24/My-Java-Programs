import java.util.Scanner;

public class RemoveCharacter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the original string:");
        String originalString = scanner.nextLine();

        System.out.println("Enter the character to remove:");
        String charToRemoveInput = scanner.nextLine();

        if (charToRemoveInput.length() != 1) {
            System.out.println("Please enter exactly one character.");
            scanner.close();
            return;
        }

        char targetChar = charToRemoveInput.charAt(0);

        String charString = String.valueOf(targetChar);

        String newString = originalString.replace(charString, "");

        System.out.println("Original String: " + originalString);
        System.out.println("String after removing '" + targetChar + "': " + newString);

        scanner.close();
    }
}