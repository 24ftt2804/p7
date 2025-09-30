public class LoopsLoopsLoops {
    public static void main(String[] args) {
        System.out.println("Below is generated using while loop:");
        int countWhile = 1;
        while (countWhile <= 20) {
            System.out.print(countWhile + " ");
            countWhile++;
        }

        System.out.println("\n\nBelow is generated using dowhile loop:");
        int countDowhile = 50;
        do{
            System.out.print(countDowhile + " ");
            countDowhile--;
        } while(countDowhile >= 35);

        System.out.println("\n\nBelow is generated using for loop:");
        char charFor;
        for(charFor = 'a'; charFor <= 'z'; charFor++){
            System.out.print(charFor + " ");
        }
    }
}
