import java.util.Scanner;
public class PrimeUsingMethod
{
    static boolean IsPrime(int n )
    {
        for (int i = 2; i < n / 2; i++)
        {
            if (n % i == 0)
                return false;
        }
                return true;
    }
        public static void main(String[]s)
        {
            Scanner sc = new Scanner(System.in);
            PrimeUsingMethod PUM = new PrimeUsingMethod();
            IO.println("enter the no u want to check prime");
            int n = sc.nextInt();
            if (IsPrime(n))
                IO.println("the no entered by u is Prime");
            else IO.println("the number entered by u is not prime");
        }
    }

