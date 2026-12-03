void main() {
    int n;
    Scanner sc = new Scanner(System.in);
    IO.print("enter a no. u want to find odd or even: ");
    n = sc.nextInt();
    if (n % 2 == 0)
        IO.println("the no u entered is even");
    else IO.println("the no u entered is odd");


}