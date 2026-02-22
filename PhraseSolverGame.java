public class PhraseSolverGame
{
    private String phrase;
    private String revealedPhrase;
    private Player player1;
    private Player player2;
    private int currentPlayerIndex;

    public String getPhrase()
    {
        return phrase;
    }

    public String getRevealedPhrase()
    {
        return revealedPhrase;
    }

    public Player getPlayer1()
    {
        return player1;
    }

    public Player getPlayer2()
    {
        return player2;
    }

    public int getCurrentPlayerIndex()
    {
        return currentPlayerIndex;
    }

    public Player getCurrentPlayer()
    {
        return currentPlayerIndex == 0 ? player1 : player2;
    }

    public void setPhrase(String p)
    {
        phrase = p != null ? p.toUpperCase() : "";
        revealedPhrase = "";
        for (int i = 0; i < phrase.length(); i++)
        {
            char c = phrase.charAt(i);
            revealedPhrase += (c == ' ' || c == '\t') ? c : '*';
        }
    }

    public void setCurrentPlayerIndex(int index)
    {
        if (index == 0 || index == 1)
        {
            currentPlayerIndex = index;
        }
    }

    public void setPlayer1(Player p)
    {
        player1 = p;
    }

    public void setPlayer2(Player p)
    {
        player2 = p;
    }

    public boolean isPhraseSolved(String guess)
    {
        return phrase != null && phrase.equalsIgnoreCase(guess != null ? guess.trim() : "");
    }

    public boolean isLetterInPhrase(char letter)
    {
        if (phrase == null) return false;
        return phrase.toUpperCase().indexOf(Character.toUpperCase(letter)) >= 0;
    }

    public void revealLetter(char letter)
    {
        if (phrase == null || revealedPhrase == null) return;
        char upper = Character.toUpperCase(letter);
        StringBuilder sb = new StringBuilder(revealedPhrase);
        for (int i = 0; i < phrase.length(); i++)
        {
            if (phrase.charAt(i) == upper)
            {
                sb.setCharAt(i, phrase.charAt(i));
            }
        }
        revealedPhrase = sb.toString();
    }

    public boolean isRevealedComplete()
    {
        return revealedPhrase != null && revealedPhrase.indexOf('*') < 0;
    }
}
