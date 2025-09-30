import java.util.Scanner;

public class OccurenceOfMaxNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter numbers, the input ends with 0 entered: ");
        int number = 1;
        int largestNumber = 0;
        int count = 0;
        while(number != 0){
            number = input.nextInt();
            if(number > largestNumber){
                largestNumber = number;
                count = 1;
            }
            else if(number == largestNumber){
                count++;
            }
        }

        System.out.println("The largest number is " + largestNumber);
        System.out.println("The occurence count of the largest number is " + count);
    }
}
