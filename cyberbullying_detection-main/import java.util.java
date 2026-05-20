// Online Java Compiler
// Use this editor to write, compile and run your Java code online

import java.util.*;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        String sentence = sc.nextLine().trim();

        // Split into words
        String[] words = sentence.split(" ");

        // Lambda to classify words
        Function<String, String> check = w -> (w.length() <= 3) ? "Short" : "Long";

        // Process and print
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            result.append(check.apply(word)).append(" ");
        }

        // Output (trim to remove last space)
        System.out.print(result.toString().trim());
    }
}