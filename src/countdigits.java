void main()
{
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();
    int i=0;
    while ( num > 0)
    {
       int num1 = num % 10;
       num = num /10;
       i++;
        IO.println(num1);
    }
    IO.println(i);
}