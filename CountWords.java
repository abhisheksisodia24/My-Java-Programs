import java.util.Scanner;

public class CountWords {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String sentence = scanner.nextLine().trim();

        if (sentence.isEmpty()) {
            System.out.println("Number of words: 0");
            scanner.close();
            return;
        }

        // Sentence को एक या अधिक spaces के आधार पर split करें
        String[] words = sentence.split("\\s+");

        System.out.println("The sentence is: " + sentence);
        System.out.println("Number of words: " + words.length);

        scanner.close();
    }
}