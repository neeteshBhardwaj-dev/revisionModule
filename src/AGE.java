void main(){
    int a;
    Scanner sc=new Scanner(System.in);
    IO.println("enter the age of the person to find if young or not");
    a=sc.nextInt();
    if (a>18)
        IO.println("the person is young and is eligible to vote ");
    else IO.println("the person is not young and can't vote ");
}