package block;

public class blockSample {
    public static void main(String[] args){
        //start declaration block
        {
            int studentNumber = 23445;
            int catMarks = 80;

            // summation of two variables
            int totalResult = studentNumber + catMarks;

            //summation
            System.out.println("The summation of the values: " + totalResult);
        }
        /* end of declaration block
         * we can therefore not access the variables or print their values out of the block
         * it will cause an error
         */

    }
}
