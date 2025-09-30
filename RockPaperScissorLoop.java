import java.util.Scanner;

public class RockPaperScissorLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String decision = "y";
        int rounds = 0;
        int userScore = 0;
        int compScore = 0;
        do{
            int limit = 3;
        int computerRPS = (int)(Math.random()*limit);

        System.out.println("Enter rock (0), paper (1), scissor(2)");
        int userRPS = input.nextInt();

        if(computerRPS==0 && userRPS==0){
            System.out.println("The computer is rock. You are rock. It is a draw.");
        }
        else if(computerRPS==1 && userRPS==1){
            System.out.println("The computer is paper. You are paper. It is a draw.");
        }
        else if(computerRPS==2 && userRPS==2){
            System.out.println("The computer is scissor. You are scissor. It is a draw.");
        }
        else if(computerRPS==0 && userRPS==1){
            System.out.println("The computer is rock. You are paper. You Win.");
            userScore++;
        }
        else if(computerRPS==0 && userRPS==2){
            System.out.println("The computer is rock. You are scissor. You Lose.");
            compScore++;
        }
        else if(computerRPS==1 && userRPS==0){
            System.out.println("The computer is paper. You are rock. You Lose.");
            compScore++;
        }
        else if(computerRPS==1 && userRPS==2){
            System.out.println("The computer is paper. You are scissor. You Win.");
            userScore++;
        }
        else if(computerRPS==2 && userRPS==0){
            System.out.println("The computer is scissor. You are rock. You Win.");
            userScore++;
        }
        else if(computerRPS==2 && userRPS==1){
            System.out.println("The computer is scissor. You are paper. You Lose.");
            compScore++;
        }

        rounds++;

        System.out.print("Enter 'y' to play again: ");
        input.nextLine();   // Had to add this so it does not interfere with the input below
        decision = input.nextLine();

        } while(decision.equalsIgnoreCase("y"));

        System.out.println("In the total of " + rounds + " round(s), You scored " + userScore + ", Computer scored " + compScore);

        if(userScore>compScore){
            System.out.println("You won the game.");
        }
        else if(userScore<compScore){
            System.out.println("You lose the game.");
        }
        else{
            System.out.println("It is a draw game.");
        }
    }
}
