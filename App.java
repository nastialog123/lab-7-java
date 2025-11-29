import java.util.Arrays;
import java.util.Scanner;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of strings:  ");
        int n = scanner.nextInt();
        scanner.nextLine(); 

        String[] input = new String[n];
        System.out.println("Enter your strings:");

        for (int i = 0; i < n; i++) {
            input[i] = scanner.nextLine();
        }

        System.out.println("\nChoose filter mode:");
        System.out.println("1 – strings shorter than average length");
        System.out.println("2 – strings longer than average length");
        int mode = scanner.nextInt();
        scanner.close();

        double averageLength = getAverageLength(input);
        String[] result = filterByAverageLength(input, averageLength, mode == 1);
        System.out.println("\nAverage length: " + averageLength);
        System.out.println("Resulting strings:");

        Arrays.stream(result).forEach(System.out::println);
    }
    static double getAverageLength(String[] arr) {
        return Arrays.stream(arr)
                .mapToInt(String::length)
                .average()
                .orElse(0);
    }
    static String[] filterByAverageLength(String[] arr, double avg, boolean shorter) {

        Predicate<String> condition = shorter
                ? s -> s.length() < avg
                : s -> s.length() > avg;

        Stream<String> stream = Arrays.stream(arr);

        return stream
                .filter(condition)        
                .toArray(String[]::new);  
    }
}
