import java.util.Scanner;

public class GameOfChance {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        System.out.println("***** WELCOME *****");
        System.out.println("This is our game of chance.\nLet's see if you won...\n");

        // Randomly generate chance outcomes
        int dice = (int) (Math.random() * 6) + 1;       // Dice roll: 1 to 6
        int coin = (int) (Math.random() * 2);           // Coin: 0 = heads, 1 = tails
        int spin = (int) (Math.random() * 4);           // Spinner: 0 = blue, 1 = red, 2 = green, 3 = yellow

        // Get user guesses
        System.out.println("What is your guess on the dice roll?");
        int diceGuess = keyboard.nextInt();

        System.out.println("What is your guess on the coin flip, Heads (H) or Tails (T)?");
        String coinGuess = keyboard.next();

        System.out.println("What is your guess on the spinner, red (r), green (g), blue (b), or yellow (y)?");
        String spinGuess = keyboard.next();

        // Track correct guesses
        boolean coinWin = false;
        boolean diceWin = false;
        boolean spinWin = false;

        System.out.println();

        // Check dice guess
        System.out.println("You rolled a " + dice);
        if (diceGuess == dice) {
            diceWin = true;
        }

        // Check coin flip
        if (coin == 0) {
            System.out.println("You flipped heads");
            if (coinGuess.equalsIgnoreCase("H")) {
                coinWin = true;
            }
        } else {
            System.out.println("You flipped tails");
            if (coinGuess.equalsIgnoreCase("T")) {
                coinWin = true;
            }
        }

        // Check spinner
        if (spin == 0) {
            System.out.println("You spun blue");
            if (spinGuess.equalsIgnoreCase("b")) {
                spinWin = true;
            }
        } else if (spin == 1) {
            System.out.println("You spun red");
            if (spinGuess.equalsIgnoreCase("r")) {
                spinWin = true;
            }
        } else if (spin == 2) {
            System.out.println("You spun green");
            if (spinGuess.equalsIgnoreCase("g")) {
                spinWin = true;
            }
        } else {
            System.out.println("You spun yellow");
            if (spinGuess.equalsIgnoreCase("y")) {
                spinWin = true;
            }
        }

        System.out.println();

        // Final results
        if (coinWin && diceWin && spinWin) {
            System.out.println("CONGRATULATIONS! You guessed all three correctly!");
        } else if (coinWin && diceWin) {
            System.out.println("You got the coin and the dice correct.");
        } else if (coinWin && spinWin) {
            System.out.println("You got the coin and the spin correct.");
        } else if (diceWin && spinWin) {
            System.out.println("You got the dice and the spin correct.");
        } else if (diceWin) {
            System.out.println("You only got the dice correct.");
        } else if (spinWin) {
            System.out.println("You only got the spin correct.");
        } else if (coinWin) {
            System.out.println("You only got the coin correct.");
        } else {
            System.out.println("Sorry, you somehow managed to get NOTHING correct.");
        }

        keyboard.close();
    }
}
