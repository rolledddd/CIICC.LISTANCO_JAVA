import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        // 1. Read input from the user
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // 2. Use StringBuilder to reverse the input string
        StringBuilder sb = new StringBuilder(input);
        String reversed = sb.reverse().toString();

        // 3. Compare the original and reversed strings using equals()
        if (input.equals(reversed)) {
            System.out.println("The input string is a palindrome.");
        } else {
            System.out.println("The input string is not a palindrome.");
            
        }

        scanner.close();
    }
}
