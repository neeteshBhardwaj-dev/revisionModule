import java.util.Scanner;

public class Calculator {
     float Sum(int a, int b)
    {
        int c;
        c=a+b;
        return c;
    }
    float Diff( int a , int b)
    {
        int c;
        c=a-b;
        return c;
    }
    float mul(int a,int b)
    {
        int c =a*b;
        return c;
    }
    float div(int a , int b)
    {
        int c =a/b;
        return c;
    }
    public static void main(String[]s)
    {
        Scanner sc = new Scanner (System.in);
        Calculator Cltr = new Calculator();
        int x = sc.nextInt();
        int y = sc.nextInt();
        float z = Cltr.Sum(x,y);
        float a = Cltr.Diff(x,y);
        float b = Cltr.mul(x,y);
        float c = Cltr.div(x,y);
        System.out.println(z+","+a+","+b+","+c);

    }
}
