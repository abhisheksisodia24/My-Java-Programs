import java.util.Scanner;
import java.util.HashSet;

public class SubsetCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n1 = scanner.nextInt();
        HashSet<Integer> set1 = new HashSet<>();
        for (int i = 0; i < n1; i++)
            set1.add(scanner.nextInt());

        int n2 = scanner.nextInt();
        int[] subsetArr = new int[n2];
        for (int i = 0; i < n2; i++)
            subsetArr[i] = scanner.nextInt();

        boolean isSubset = true;
        for (int num : subsetArr) {
            if (!set1.contains(num)) {
                isSubset = false;
                break;
            }
        }

        System.out.println(isSubset);
        scanner.close();
    }
}