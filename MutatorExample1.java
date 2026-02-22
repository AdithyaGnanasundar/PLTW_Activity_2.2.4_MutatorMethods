public class MutatorExample1
{
    public static void main(String[] args)
    {
        Player p = new Player();
        p.setName("Player 1");

        p.setName("Updated Player");
        p.setPoints(100);

        System.out.println(p.getName());
        System.out.println(p.getName() + " has " + p.getPoints() + " points");
    }
}
