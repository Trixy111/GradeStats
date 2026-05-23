import java.util.Scanner;
public class GradeStats {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double total = 0;
        double max = Double.MIN_VALUE;
        double min = Double.MAX_VALUE;
        System.out.println("=== Grade Statistics Program ===");
        System.out.println("Enter 10 grades (each must be between 0.0 and 100.0):");
        // For-loop reads exactly 10 valid grades
        for (int i = 0; i < 10; ) {
            System.out.print("Enter grade " + (i + 1) + ": ");
            // Prevent crash if user types non-numeric input
            if (!scanner.hasNextDouble()) {
                System.out.println("  Invalid input. Please enter a numeric grade.");
                scanner.next(); // discard bad input to prevent endless loop
                continue;
            }
            double grade = scanner.nextDouble();
            // Validate range
            if (grade < 0.0 || grade > 100.0) {
                System.out.println("  Out of range. Please enter a grade between 0.0 and 100.0.");
                continue;
            }
            total += grade;
            if (grade > max) max = grade;
            if (grade < min) min = grade;
            i++; // increment only for valid input
        }
        double average = total / 10;
        System.out.println("\n=== Results ===");
        System.out.printf("Average: %.2f%n", average);
        System.out.printf("Maximum: %.2f%n", max);
        System.out.printf("Minimum: %.2f%n", min);
        scanner.close();
    }
}
