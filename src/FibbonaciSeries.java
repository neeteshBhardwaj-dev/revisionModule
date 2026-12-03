import java.util.Scanner;

public class FibbonaciSeries {
    public static void main(String[]s)
    {
        Scanner sc = new Scanner(System.in);
        int a = 0, b = 1;
        IO.println("enter n");
        int n = sc.nextInt();
        System.out.println(a);
        System.out.println(b);
        while (n>0)
        {
            int c = a+b;
            IO.println(c);
            a=b;
            b=c;
            n--;
        }
    }
}
