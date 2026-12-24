import java.util.Arrays;

public class Part2A2 {

    // A2. Marks Analysis
    public static void main(String[] args) {

        int[] marks = {72, 45, 91, 60, 88, 35, 77};

        int highest = marks[0];
        int lowest = marks[0];
        int sum = 0;

        // Find highest, lowest and sum
        for (int mark : marks) {

            if (mark > highest) {
                highest = mark;
            }

            if (mark < lowest) {
                lowest = mark;
            }

            sum += mark;
        }

        // Calculate average
        double avg = (double) sum / marks.length;

        // Count marks above average
        int aboveAverage = 0;

        for (int mark : marks) {
            if (mark > avg) {
                aboveAverage++;
            }
        }

        // Find second-highest distinct mark without sorting
        int secondHighest = Integer.MIN_VALUE;

        for (int mark : marks) {
            if (mark < highest && mark > secondHighest) {
                secondHighest = mark;
            }
        }

        // Reverse the array in place
        for (int i = 0; i < marks.length / 2; i++) {

            int temp = marks[i];
            marks[i] = marks[marks.length - 1 - i];
            marks[marks.length - 1 - i] = temp;
        }

        // Display results
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
        System.out.printf("Average: %.2f%n", avg);
        System.out.println("Above average: " + aboveAverage);
        System.out.println("Second highest: " + secondHighest);
        System.out.println("Reversed: " + Arrays.toString(marks));
    }
}