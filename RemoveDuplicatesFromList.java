import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class RemoveDuplicatesFromList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        List<String> listWithDuplicates = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            listWithDuplicates.add(scanner.next());
        }

        HashSet<String> set = new HashSet<>(listWithDuplicates);
        List<String> listWithoutDuplicates = new ArrayList<>(set);

        System.out.println(listWithoutDuplicates);
        scanner.close();
    }
}