import java.util.Scanner;

public class NumberChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int counter = 0;
        int total = 0;
        int evenCount = 0;
        int negativeCount = 0;
        for (int count = 1; count <= 3; count = count + 1) {
            System.out.print("Enter a whole number: ");
            int number = input.nextInt();
            total = total + number;
            if (number > 0) {
                System.out.println("The number is positive.");
                counter = counter + 1;
            } else if (number < 0) {
                System.out.println("The number is negative.");
                negativeCount = negativeCount + 1;
            } else {
                System.out.println("The number is zero.");
            }
            if (number % 2 == 0) {
                System.out.println("The number is even.");
                evenCount = evenCount + 1;
            } else {
                System.out.println("The number is odd.");
            }
        }
        double average = (double) total / 3;

        System.out.println("You entered " + counter + " positive numbers.");
        System.out.println("You entered " + negativeCount + " negative numbers.");
        System.out.println("You entered " + evenCount + " even numbers.");
        System.out.println("The total of the numbers entered is " + total + ".");
        System.out.printf("The average of the numbers entered is %.2f.%n", average);
    }

}
