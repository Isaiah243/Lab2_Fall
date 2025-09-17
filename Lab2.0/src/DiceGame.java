import java.util.Random;
import java.util.Scanner;

public class DiceGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Enter the Dice Game!");
        System.out.println("Rolling four dice...");

        int d1 = 1 + random.nextInt(6);  
        int d2 = 1 + random.nextInt(6);  
        int d3 = 1 + random.nextInt(6);  
        int d4 = 1 + random.nextInt(6);  
        int firstRollSum = d1 + d2 + d3 + d4;

        System.out.println("You rolled: " + firstRollSum);

        
        boolean hasWon = false;
        boolean hasLost = false;

                if (firstRollSum == 7 || firstRollSum == 11 || firstRollSum == 15 || firstRollSum == 21) {
            hasWon = true;
            System.out.println("You win with a roll of " + firstRollSum + "!");
        } else if (firstRollSum == 13) {
            hasLost = true;
            System.out.println("You lose with a roll of 13.");
        } else if (firstRollSum == 10 || firstRollSum == 12 || firstRollSum == 19 || 
                   firstRollSum == 20 || firstRollSum == 22 || firstRollSum == 23 || firstRollSum == 24) {
            hasLost = true;
            System.out.println("You lose with a roll of " + firstRollSum + ".");
        } else {
           
            int goal = firstRollSum;
            System.out.println("Your goal number is " + goal + ". Try to roll it again to win!");

          
            while (!hasWon && !hasLost) {
                System.out.println("Rolling again...");
               
                d1 = 1 + random.nextInt(6);
                d2 = 1 + random.nextInt(6);
                d3 = 1 + random.nextInt(6);
                d4 = 1 + random.nextInt(6);
                int nextRollSum = d1 + d2 + d3 + d4;

                System.out.println("You rolled: " + nextRollSum);

                
                if (nextRollSum == goal) {
                    hasWon = true;
                    System.out.println("You win by rolling " + nextRollSum + " again!");
                } else if (nextRollSum == 13) {
                    hasLost = true;
                    System.out.println("You lose with a roll of 13.");
                } else if (nextRollSum == 10 || nextRollSum == 12 || nextRollSum == 19 || 
                           nextRollSum == 20 || nextRollSum == 22 || nextRollSum == 23 || nextRollSum == 24) {
                    hasLost = true;
                    System.out.println("You lose with a roll of " + nextRollSum + ".");
                }
            }
        }

        scanner.close();
    }
}
