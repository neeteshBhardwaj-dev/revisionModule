import org.w3c.dom.ls.LSOutput;

public class StarPattern {
    public static void main(String[]s)
    {
        for ( int i = 0; i<=4 ; i++)
        {
            for ( int j = 0 ; j<=4 ; j++)
            {
                if (i>=j)
                    System.out.print("*");
                //else IO.println(" ");

            }
            System.out.println(" ");
        }
        System.out.println(" ");
        for ( int i = 0; i<=4 ; i++)
        {
            for ( int j = 0 ; j<=4 ; j++)
            {
                if (i<=j)
                    System.out.print("*");
                //else IO.println(" ");

            }
            System.out.println(" ");
        }
    }

}

