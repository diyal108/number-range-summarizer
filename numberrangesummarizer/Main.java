package numberrangesummarizer;

import java.util.Collection;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){

    Scanner scanner = new Scanner(System.in);
    NumberRangeSummarizer summarizer = new NumberRangeSummarizerImpl();

    System.out.print("Enter comma-sperated numbers: ");
    String input = scanner.nextLine();

    try {
        Collection<Integer> numbers = summarizer.collect(input);
        String result = summarizer.summarizeCollection(numbers);

        System.out.println("Summarized range: " + result);

    } catch (IllegalArgumentException exception) {
        System.out.println("Invalid input: " + exception.getMessage());
    }

    scanner.close();

    }

    
}
