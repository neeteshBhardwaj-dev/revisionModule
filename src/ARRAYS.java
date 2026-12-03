void main()
{
    Scanner sc = new Scanner(System.in);
   /* int size = sc.nextInt();
    int a[]= new int[size];

    for (int i = 0;i<10;i++)
    {
        a[i]=sc.nextInt();
        System.out.println("the required array element is "+a[i]);

    }*/
    int array[]={1,2,3,4,5,6,7,8,9,10};
   /* int num=0;
   for(int i = 0;i<array.length;i++)
   {
       if(array[i]>num)
           num=array[i];
   }
   IO.println("the max for the required array is "+num);*/
   /* int num = 5;
    for (int i = 0; i< array.length;i++)
    {
        if (array[i]==num)
            System.out.println("element found at position "+i);
    }*/
    /*int max1=0,max2=0;
    for (int i=0;i< array.length;i++)
    {
        if(array[i]>max1) {
            max2 = max1;
            max1 = array[i];
        } else if (array[i]>max2) {
            max2=array[i];

        }

    }
    IO.println(max1);
    IO.println(max2);*/

    int temp =array[array.length-1];
    for (int i = array.length-2;i>=0;i--)
    {
        array[i+1]=array[i];
    }
    array[array.length-1]=temp;
    for(int x:array)
        IO.print(x+" ,");
}