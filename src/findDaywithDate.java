import javax.swing.*;

void main()
{
    String Date;
    int Month=0, YearNo;
    Scanner sc=new Scanner(System.in);
    IO.print("Enter the date for which you want to find day in format dd/mm/yyyy : ");
    Date=sc.nextLine();
    String date=Date.substring(0,Date.indexOf("/"));
    String month=Date.substring(3,Date.lastIndexOf("/"));
    String year=Date.substring(6,Date.lastIndexOf("/")+5);
   // IO.println(date+month+year);
    int num1=Integer.parseInt(year);
    int DATE = Integer.parseInt(date);
    int num2=num1%100;
    int num3=num1-num2;
    if (num3 % 400 == 100)
    {
        YearNo = 5;
    }
    else if (num3 % 400 ==200)
    {
         YearNo = 3;
    }
    else if (num3 % 400 ==300)
    {
         YearNo = 1;
    }
    else
    {
         YearNo = 0;
    }
    if (num2 % 4 == 0) {
        Month = switch (month)
        {
            case "01", "04", "07" -> 0;
            case "02", "08" -> 3;
            case "03", "11" -> 4;
            case "05" -> 2;
            case "06" -> 5;
            case "10" -> 1;
            case "09", "12" -> 6;
            default -> Month;
        };
    }
        else{
            Month = switch (month)
        {
            case "01", "10" ->  1;
            case "02", "03", "11" -> 4;
            case "04", "07" -> 0;
            case "05" -> 2;
            case "08" -> 3;
            case "06" -> 5;
            case "09", "12" -> 6;
            default -> Month;
        };

    }

        int result = DATE+ Month + YearNo + num2 + num2%4 + 5;
        if (result % 7 == 0)
        {
            IO.println("The Day for "+Date+" is SUNDAY");
        }
        else if(result % 7 == 1)
        {
        IO.println("The Day for "+Date+" is MONDAY");
        }
        else if(result % 7 == 2)
        {
            IO.println("The Day for "+Date+" is TUESDAY");
        }
        else if(result % 7 == 3)
        {
            IO.println("The Day for "+Date+" is WEDNESDAY");
        }
        else if(result % 7 == 4)
        {
            IO.println("The Day for "+Date+" is THURSDAY");
        }
        else if(result % 7 == 5)
        {
            IO.println("The Day for "+Date+" is FRIDAY");
        }
        else if(result % 7 == 6)
        {
            IO.println("The Day for "+Date+" is SATURDAY");
        }
        else {
            IO.println("you have some wrong input");
        }





}