package dowhile_loop;
import java.util.Scanner;

public class doWhileSample {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Store correct student number
        int correctStudentNumber = 5555;

        //store password
        String correctPassword = "Bless26";

        int studentNumber;
        String password;

        // do...while loop
        do {

            System.out.print("Enter student number: ");
            studentNumber = input.nextInt();

            System.out.print("Enter password: ");
            password = input.next();

            if (studentNumber == correctStudentNumber && password.equals(correctPassword)) {
                System.out.println("Access Granted");
            } else {
                System.out.println("Incorrect credentials. Try again.");
            }

        } while (!(studentNumber == correctStudentNumber && password.equals(correctPassword)));

        input.close();
    }
}
