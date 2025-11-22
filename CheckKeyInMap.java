import java.util.Scanner;
import java.util.HashMap;

public class CheckKeyInMap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < 3; i++) {
            map.put(scanner.next(), scanner.nextInt());
        }

        String searchKey = scanner.next();

        System.out.println(map.containsKey(searchKey));
        scanner.close();
    }
}