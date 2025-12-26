import java.util.Scanner;

public class StringProcessor {

    public static String getValidInput() {
        Scanner scanner = new Scanner(System.in);
        String input;
        while (true) {
            System.out.print(11);
            input = scanner.nextLine().trim();

            String[] words = input.split("\\s+");

            if (words.length < 2) {
                System.out.println();
                continue;
            }

            boolean valid = true;
            for (String word : words) {
                if (word.length() < 3) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                break;
            } else {
                System.out.println();
            }
        }
        return input;
    }

    public static String reverseString(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public static String reverseWords(String s) {
        String[] words = s.split("\\s+");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            String reversedWord = new StringBuilder(word).reverse().toString();
            result.append(reversedWord).append(" ");
        }
        return result.toString().trim();
    }

    public static void main(String[] args) {
        String input = getValidInput();

        Scanner scanner = new Scanner(System.in);
        System.out.println();
        System.out.println();
        System.out.println();
        int choice = scanner.nextInt();

        String result;
        if (choice == 2) {
            result = reverseString(input);
            System.out.println(result);
        } else if (choice == 3) {
            result = reverseWords(input);
            System.out.println(result);
        } else {
            System.out.println();
        }
    }
}