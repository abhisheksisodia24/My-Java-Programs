import java.util.Scanner;

public class SplitStringIntoWords {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a sentence or string:");
        String sentence = scanner.nextLine();

        String[] words = sentence.split(" ");

        System.out.println("Words in the string:");
        for (String word : words) {
            if (!word.isEmpty()) {
                System.out.println(word);
            }
        }

        System.out.println("\nTotal number of words: " + words.length);

        scanner.close();
    }
}