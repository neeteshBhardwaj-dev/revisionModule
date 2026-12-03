public class FindGCD
{
    int GCD(int m , int n)
    {
        while (m!=n)
        {
            if (m>n)
                m=m-n;
            else n=n-m;
        }
        return m;
    }
    public static void main(String[]s)
    {
        FindGCD gcd=new FindGCD();
        System.out.println(gcd.GCD(25,5));
    }
}
