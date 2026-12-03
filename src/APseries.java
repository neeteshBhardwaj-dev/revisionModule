import java.util.Scanner;

public class APseries
{
    public static void main(String[]s)
    {
        Scanner sc = new Scanner( System.in);
        IO.println("this is a program to print the required AP series\n");
        IO.println("Enter the first no.");
        int a = sc.nextInt();
        IO.println("enter the value of no n");
        int n = sc.nextInt();
        IO.println("enter the common difference d");
        int d = sc.nextInt();
        int an = a + (n -1) * d;
        System.out.println(an);


    }
}
