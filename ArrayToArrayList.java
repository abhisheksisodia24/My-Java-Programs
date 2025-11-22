import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayToArrayList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        String[] arr = new String[n];
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextLine();
        }

        List<String> list = new ArrayList<>(Arrays.asList(arr));
        System.out.println(list);
        scanner.close();
    }
}