import java.util.Scanner;

public class MutatorError
{
    public static void main(String[] args)
    {
        Player p = new Player();
        System.out.println("Enter Player Name:");
        Scanner sc = new Scanner(System.in);
        String newName = sc.nextLine();

        p.name = newName;
    }
}
