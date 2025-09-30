import java.util.Scanner;

public class FibonacciNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int f0 = 0;
        int f1 = 1;
        int count = 1;
        System.out.print("Please enter the term : ");
        int number = input.nextInt();

        while (count != number) {
            f1 = f0 + f1;   // e.g f1 becomes f2
            f0 = f1 - f0;   // e.g f0 becomes f1
            count++;
        }

        System.out.println("At term " + number + " the number is " + f1);
    }
}
