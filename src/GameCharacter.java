import java.util.Scanner;

public class GameCharacter
{
    int health = 100;
     String name;
    int damage(int amount)
    {
        health=health - amount;
        return health;
    }
    int heal()
    {
        int heal = 20;
        health = health + heal;
        return health;
    }
   void displayStatus()
    {
        IO.println(name+"'s current health is "+health);
        IO.println("-----------------------------------");
        //return null;
    }
    public static void main(String[]s)
    {
     int damage;
        Scanner sc = new Scanner(System.in);
        GameCharacter GC = new GameCharacter();
        GC.name = sc.next();
        GC.displayStatus();
        IO.println("do u want to take a damage");
        String answer = sc.next();
        if (answer.equals("yes")) {
            IO.println("enter your damage amount");
            damage = sc.nextInt();
            GC.damage(damage);
            GC.displayStatus();
        }
        IO.println("you r damaged, take some potion to heal,press 1 to heal");
        int i = sc.nextInt();
        if (i==1)
        {
            GC.heal();
            GC.displayStatus();
        }
    }
}