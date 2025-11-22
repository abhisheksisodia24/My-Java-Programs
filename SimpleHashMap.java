import java.util.Scanner;
import java.util.HashMap;

public class SimpleHashMap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < 3; i++) {
            String key = scanner.next();
            int value = scanner.nextInt();
            map.put(key, value);
        }

        String searchKey = scanner.next();

        System.out.println(map.getOrDefault(searchKey, -1));
        scanner.close();
    }
}