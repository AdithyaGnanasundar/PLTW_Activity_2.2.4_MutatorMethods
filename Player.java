import java.util.Scanner;

public class Player
{
    private String name;
    private int points;

    public String getName()
    {
        return name;
    }

    public int getPoints()
    {
        return points;
    }

    public void setName(String n)
    {
        name = n;
    }

    public void setName()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Player Name:");
        String input = sc.nextLine();
        if (input.length() > 10)
        {
            name = input.substring(0, 10);
        }
        else
        {
            name = input;
        }
    }

    public void setPoints(int p)
    {
        points = p;
    }
}
