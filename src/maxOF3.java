void main()
{
    float a,b,c;
    Scanner sc=new Scanner(System.in);
    IO.print("enter all the three no.s you want to find greatest: ");
    a=sc.nextFloat();
    b=sc.nextFloat();
    c=sc.nextFloat();
    if (a>b && a>c){
        IO.println(a+" is the greatest of all");
    } else if (b>a && b>c) {
        IO.println(b+" is the greatest of the three");

    } else if (c>a && c>b) {
        IO.println(c+" is the greatest of all");

    }
    else IO.println("you entered the wrong input");;
}