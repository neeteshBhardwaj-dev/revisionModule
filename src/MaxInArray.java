import java.util.Scanner;

public class MaxInArray {
    int findMax(int []a)
    {
        int num =0;
        for ( int i =0;i<a.length;i++)
        {

            if (a[i]>num)
                num = a[i];
        }
        return num;
    }
    public static void main(String[]s)
    {
        Scanner sc= new Scanner(System.in);
        int a[] = new int[10];
        for (int i =0 ;i< a.length;i++)
        {
            a[i]=sc.nextInt();
        }
        MaxInArray MIA = new MaxInArray();
        System.out.println("the maximum element of the array is "+MIA.findMax(a));
    }
}
