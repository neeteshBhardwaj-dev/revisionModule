void main()
{
    Scanner sc = new Scanner(System.in);
    IO.println("enter any no of your choice to find if palindrome");
    int num = sc.nextInt();
    int num2 = num;
    int sum = 0 ;
    while (num > 0)
    {
        int num1 = num% 10;
        sum = sum + num1*num1*num1;
        num = num / 10 ;
    }
    if ( num2 == sum)
        IO.println("the no u entered is armstrong");
    else IO.println("the no is not armstrong");
}