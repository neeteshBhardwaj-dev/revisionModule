import java.util.Scanner;

public class APseriesusingLoop {
    public static void main(String[]s)
    {
        System.out.println("enter a");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("enter n");
        int n = sc.nextInt();
        System.out.println("enter d");
        int d = sc.nextInt();
        while(n>0)
        {
            System.out.println(a);
            a = a + d;
            n--;
        }
        //System.out.println(a);
    }
}
