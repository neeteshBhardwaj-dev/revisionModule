import java.util.Scanner;

public class GPseries {
    public static void main(String[]s)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a");
        int a = sc.nextInt();
        System.out.println("enter n");
        int n = sc.nextInt();
        System.out.println(" enter r");
        int r = sc.nextInt();
        while (n>0)
        {
            System.out.println(a);
            a = a*r;
            n--;
        }

    }
}
