void main()
{
    Scanner sc= new Scanner(System.in);
    IO.println("enter a number you want to display the digits");
    int num=sc.nextInt();
    while (num>0)
    {
        int num1 = num%10;
        num= num / 10;
        IO.println(num1);
    }

}