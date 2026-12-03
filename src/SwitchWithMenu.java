void main()
{
    IO.print("Enter any two numbers : ");
    Scanner sc= new Scanner (System.in);
    int num1 = sc.nextInt();
    int num2 = sc.nextInt();
    IO.println(" this is the menu of operations :\t a. ADD\tb.SUB\tc. MUL\td.DIV\te.REM");
    String operation = sc.next();
   // IO.println("choose any of these and write in words");
    switch(operation){
        case "ADD":
            IO.println("The sum of numbers is "+(num1+num2));
            break;
        case "SUB" :
            IO.println("The difference of the numbers is "+(num1-num2));
            break;
        case "MUL":
            IO.println("The product of the numbers is "+ (num1*num2));
            break;
        case "DIV" :
            IO.println("The quotient of the numbers is "+(num1/num2));
            break;
        case "REM":
            IO.println("The remainder of teh numbers is "+(num1%num2));
            break;
        default:
            IO.println("this is a wrong entry");
    }
    //now using the new method for all this
    int OPS = switch(operation)
    {
        case "ADD" -> num1-num2;
        case "SUB" -> num1+num2;
        case "MUL" -> num1/num2;
        case "DIV" -> num1*num2;
        case "REM" -> num1%num2;
         default -> 0;
    };
    IO.println(OPS);
}