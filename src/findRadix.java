void main(){
    Scanner sc= new Scanner(System.in);
    IO.println("enter a number to find the radix");
    String num =sc.nextLine();
    if(num.matches("[01]+"))
        IO.println("this is a binary no with radix 2");
    else if (num.matches("[0-7]+"))
        IO.println("this is an octal no. with radix 8");
    else if (num.matches("[0-9a-zA-Z]+"))
        IO.println("this is a hexadecimal no. with radix 16");
    else IO.println("you have entered wrong input");
}