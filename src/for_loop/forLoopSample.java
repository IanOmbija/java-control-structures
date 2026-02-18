package for_loop;
import java.util.Scanner;
public class forLoopSample {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Prompt user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // outer loop
        for (int i = number; i >= 0; i--) {

            // inner loop to print to 0
            for (int j = i; j >= 0; j--) {
                System.out.print(j);
            }

            // move to the next
            System.out.println();
        }

        input.close();
    }
}
