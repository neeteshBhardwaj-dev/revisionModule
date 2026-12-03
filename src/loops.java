void main()
{
    Scanner sc = new Scanner(System.in);
    int i=1;
    IO.println("enter the no of which you want the multiplication table");
    int num = sc.nextInt();
    while (i<11){
        int result = num * i;
        IO.println(num+" X "+i+" = "+result);
        i = i+1;
    }
    // now find the sum of n no.s
    IO.println(" Here on this panel you can add numbers within a range");
    int j=1,result2=0;
    IO.println("Enter the starting range : ");
   // Scanner sc = new Scanner (System.in);
    int num1 = sc.nextInt();
    IO.println("Enter the final range : ");
    int num2 = sc.nextInt();
    IO.println(" enter your preferance of adding \t NATURAL \t EVEN \t ODD \t ");
    String num3 = sc.next();
    if (num3.equals("NATURAL"))
    {
        while (j<num2+1)
        {
            result2=result2+num1;
            num1=num1+1;
            j=j+1;
        }
        IO.println(" the sum is "+result2);
    } else if (num3.equals("EVEN")) {
        if (num1 % 2 == 0)
        {
            while (j < num2 + 2)
            {
                result2 = result2 + num1;
                num1 = num1 + 2;
                j = j + 2;
            }
            IO.println(" the sum of the even no.s is "+result2);
        }
        else
        {
            while(j<num2+2)
            {
                result2=result2+num1+1;
                num1=num1+2;
                j=j+2;
            }
            IO.println("the sum of the numbers is " +result2);
        }

    }
    else {
        if (num1 % 2 == 0)
        {
            while (j < num2 + 1) {
                result2 = num1 + result2 + 1;
                num1 = num1 + 3;
                j = j + 2;
            }
            IO.println("the sum of odd numbers is " + result2);
        }
        else
        {
            while (j<num2+1)
            {
                result2=result2+1;
                num1=num1+2;
                j=j+2;
            }
            IO.println("the sum of the odd no.s is "+ result2);
        }
    }

}