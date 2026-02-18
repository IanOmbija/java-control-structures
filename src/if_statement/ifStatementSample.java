package if_statement;
import java.util.Scanner;

public class ifStatementSample {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        //Height
        System.out.print("Enter your height in feet: ");
        double height = input.nextDouble();

        //If statement
        if (height >= 6.0) {
            System.out.println("Tall");
        } else if (height >= 5.7 && height <= 6.0) {
            System.out.println("Average");
        } else {
            System.out.println("Short");
        }
        input.close();
    }
}
