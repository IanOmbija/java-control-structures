package while_loop;
import java.util.Scanner;

public class whileLoopSample {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);


        //User prompt
        System.out.println("Enter a number: ");
        int inputNumber = input.nextInt();

        //count variable
        int counter = 1;

        while(counter <= inputNumber){
            System.out.println(counter);
            counter++;
        }
        input.close();
    }
}
