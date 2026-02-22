import java.util.Scanner;

public class PhraseSolver
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        PhraseSolverGame game = new PhraseSolverGame();

        Player p1 = new Player();
        Player p2 = new Player();
        p1.setName("Player 1");
        p2.setName("Player 2");
        p1.setPoints(0);
        p2.setPoints(0);
        game.setPlayer1(p1);
        game.setPlayer2(p2);

        System.out.print("Enter the phrase to guess (hidden from other player): ");
        String phrase = sc.nextLine();
        game.setPhrase(phrase);

        game.setCurrentPlayerIndex(0);

        boolean gameOver = false;
        while (!gameOver)
        {
            System.out.println("\nCurrent phrase: " + game.getRevealedPhrase());
            System.out.print(game.getCurrentPlayer().getName() + ", enter your guess (full phrase or single letter): ");
            String guess = sc.nextLine().trim();

            if (guess.length() == 0)
            {
                System.out.println("Please enter a guess.");
                continue;
            }

            if (guess.length() > 1)
            {
                if (game.isPhraseSolved(guess))
                {
                    System.out.println("Correct! " + game.getCurrentPlayer().getName() + " wins!");
                    gameOver = true;
                }
                else
                {
                    System.out.println("Wrong phrase. Switch to other player.");
                    game.setCurrentPlayerIndex(1 - game.getCurrentPlayerIndex());
                }
            }
            else
            {
                char letter = guess.charAt(0);
                if (game.isLetterInPhrase(letter))
                {
                    game.revealLetter(letter);
                    System.out.println("Good guess! The letter is in the phrase.");
                    if (game.isRevealedComplete())
                    {
                        System.out.println("Phrase complete! " + game.getCurrentPlayer().getName() + " wins!");
                        gameOver = true;
                    }
                }
                else
                {
                    System.out.println("Wrong. That letter is not in the phrase. Switch to other player.");
                    game.setCurrentPlayerIndex(1 - game.getCurrentPlayerIndex());
                }
            }
        }

        sc.close();
    }
}
