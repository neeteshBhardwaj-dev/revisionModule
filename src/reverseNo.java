import java.util.Scanner;

public class reverseNo {
    public static void main(String[]s)
    {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum = 0;
        while( num > 0)
        {
           int num1 = num % 10;
            sum = sum * 10 + num1;
            num = num / 10 ;
        }
        IO.println(sum);
    }
}
