import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class MergeTwoLists {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n1 = scanner.nextInt();
        List<Integer> list1 = new ArrayList<>();
        for (int i = 0; i < n1; i++)
            list1.add(scanner.nextInt());

        int n2 = scanner.nextInt();
        List<Integer> list2 = new ArrayList<>();
        for (int i = 0; i < n2; i++)
            list2.add(scanner.nextInt());

        list1.addAll(list2);

        System.out.println(list1);
        scanner.close();
    }
}