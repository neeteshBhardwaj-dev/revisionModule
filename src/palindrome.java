import java.util.Scanner;

public class palindrome {
    public static void main(String[]s)
    {
        Scanner sc = new Scanner(System.in);
        IO.println("enter the number to check palindrome");
        int num = sc. nextInt();
        int rem = num;
        int sum = 0;
        while ( num > 0)
        {
            int num1 = num %10 ;
            sum = sum * 10 +num1;
            num = num / 10;
        }

        if ( rem == sum)
        {
            IO.println("the no is palindrome");
        }
        else IO.println("not a palindrome no");
    }
}
