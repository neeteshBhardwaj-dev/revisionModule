import java.util.Scanner;

public class FACTORIAL {
    public static void main(String[]s)
    {
        Scanner sc= new Scanner(System.in);
        IO.println("enter the no of which u want the factorial ");
        int num=sc.nextInt();
        int fact=1;
        int i=num;
        while(i>0)
        {
            fact = fact * num;
            num--;
            i--;
            if (num>0)
                IO.println("the factorial no is "+num);
        }
        IO.println(fact);
    }

}
