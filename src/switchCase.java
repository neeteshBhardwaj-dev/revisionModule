void main()
{
    IO.println("enter a no. between one to seven ");
    Scanner sc = new Scanner(System.in);
    int a=sc.nextInt();
   String A= switch (a)
    {
        case 1 -> "Monday";
        case 2 -> "Tuesday";
        case 3 -> "Wednesday";
        case 4 -> "Thursday";
        case 5 -> "Friday";
        case 6 -> "Saturday";
        case 7 -> "Sunday";
        default -> "A";
    };
    IO.println(A);

    //traditional or old method to do the same with the switch statements
    switch (a){
        case 1 :
            IO.println("january");
            break;
        case 2 :
            IO.println("February");
            break;
        case 3 :
            IO.println("March");
            break;
        default:
            IO.println("you have some wrong entry");
    }
}