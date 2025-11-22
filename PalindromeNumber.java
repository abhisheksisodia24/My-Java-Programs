import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();

        if (x < 0 || (x % 10 == 0 && x != 0)) {
            System.out.println(false);
            return;
        }

        int reversedNumber = 0;
        int original = x;

        while (x > 0) {
            reversedNumber = reversedNumber * 10 + x % 10;
            x /= 10;
        }

        System.out.println(original == reversedNumber);
        scanner.close();
    }
}