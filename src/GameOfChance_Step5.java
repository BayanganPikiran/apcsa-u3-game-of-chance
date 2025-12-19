import java.util.Scanner;

public class GameOfChance_Step5 {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        // STEP 1: Program setup + welcome output
        System.out.println("***** WELCOME *****");
        System.out.println("This is our game of chance.\nLet's see if you won...\n");

        // STEP 2: Collect user guesses
        System.out.println("What is your guess on the dice roll?");
        int diceGuess = keyboard.nextInt();

        System.out.println("What is your guess on the coin flip, Heads (H) or Tails (T)?");
        String coinGuess = keyboard.next();

        System.out.println("What is your guess on the spinner, red (r), green (g), blue (b), or yellow (y)?");
        String spinGuess = keyboard.next();

        // STEP 3: Randomly generate chance outcomes
        int dice = (int) (Math.random() * 6) + 1;  // 1 to 6
        int coin = (int) (Math.random() * 2);      // 0 = heads, 1 = tails
        int spin = (int) (Math.random() * 4);      // 0..3 (colors later)

        // STEP 4: Track which guesses are correct
        boolean diceWin = false;
        boolean coinWin = false;
        boolean spinWin = false;

        System.out.println();

        // STEP 5: Check the dice guess
        System.out.println("You rolled a " + dice);
        if (diceGuess == dice) {
            diceWin = true;
        }

        keyboard.close();
    }
}
