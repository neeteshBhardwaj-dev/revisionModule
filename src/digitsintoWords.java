import java.util.Scanner;

public class digitsintoWords {
    public static void main( String[]s)
    {
        Scanner sc = new Scanner ( System.in);
        int num = sc.nextInt();
        //int NUM = 0;
        while ( num > 0)
        {
           int num1 = num % 10;
          switch (num1)
          {
              case 0 :
                  IO.println("zero");
              break;
              case 1 :
                  IO.println("one");
                  break;
              case 2 :
                  IO.println("two");
                  break;
              case 3 :
                  IO.println("three");
                  break;
              case 4 :
                  IO.println("four");
                  break;
              case 5 :
                  IO.println("five");
                  break;
              case 6 :
                  IO.println("six");
                  break;
              case 7 :
                  IO.println("seven");
                  break;
              case 8 :
                  IO.println("eight");
                  break;
              case 9 :
                  IO.println("nine");
                  break;

          }
          num = num / 10;
        }
    }
}
