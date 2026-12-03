import java.util.Scanner;
public class expression {
    public static void main(String[] args){
        float length, breadth,height;
        Scanner sc=new Scanner(System.in);
        length=sc.nextFloat();
        breadth=sc.nextFloat();
        height= sc.nextFloat();
        float areaOFrectangle = length*breadth;
        System.out.println(areaOFrectangle);
        float volumeOFcuboid=length*breadth*height;
        System.out.println(volumeOFcuboid);
    }
}
