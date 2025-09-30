import java.util.Scanner;

public class CountingNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter an integer, the input ends if it is 0:");
        int number = 1;
        int posNumber = 0;
        int negNumber = 0;
        double totalNumber = 0; // Had to change these to double because after calculation
        double count = 0;       // of average was done, the decimal numbers were wrong
        Boolean adaNumber = false;

        while(number != 0){
            number = input.nextInt();
            if(number>0){
                posNumber++;
                count++;
                totalNumber = totalNumber + number;
                adaNumber = true;
            }
            else if(number<0){
                negNumber++;
                count++;
                totalNumber = totalNumber + number;
                adaNumber = true;
            }
        }

        if(adaNumber){
            System.out.println("The number of positive is " + posNumber);
            System.out.println("The number of negative is " + negNumber);
            System.out.println("The total is " + totalNumber);
        
            double average = (totalNumber/count);
            System.out.printf("The average is %.2f", average);
        }
        else{
            System.out.println("No number is added except for 0 to end the program.");
        }
    }
}
