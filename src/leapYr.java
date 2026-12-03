void main(){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter a year to find leap or not");
    int n=sc.nextInt();
    if (n%100==0)
    {
        if (n%400==0)
            IO.println(n+" is a leap year");
        else IO.println(n+" is not a leap year");
    }
    else if (n%4==0)
        IO.println(n+" is a leap year");
    else IO.println(n+ " is not a leap year");

}