import java.util.Scanner;

class LearningMethods
{
   /* int max(int a, int b)
    {
        if(a>b)
            return a;
        else return b;
    }
    public static void main(String[]s)
    {
        LearningMethods L = new LearningMethods();
        Scanner sc = new Scanner(System.in);
        int x=sc.nextInt();
        int y =sc.nextInt();
        int c = L.max( x ,  y);
        System.out.println(c);
    }*/
   int add(int a, int b)
   {
       int z;
       z= a+b;
       return z;
   }
    public static void main(String[]s)
    {
        Scanner sc=new Scanner(System.in);
        LearningMethods L = new LearningMethods();
        int x = sc.nextInt();
        int y = sc.nextInt();
        int c = L.add(x,y);
        System.out.println(c);


    }


}