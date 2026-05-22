//Program to find the minimum element of an array using recursion
import java.util.Scanner;
public class ProgR8
{
    static int min;
    public static void main (String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter an array of 5 numbers");
        int a[]= new int [5];
        for (int i=0; i<5; i++)
        a[i]=sc.nextInt();
        sc.close();
        min=a[1];
        ProgR8 obj=new ProgR8();
        obj.fmin(a,5);
        System.out.println("The minimum element is "+min);
     }
   void fmin(int arr[],int n)
   {
      if (n==0)
      System.out.print("");
      else
      {
        if (arr[n-1]<min)
        min=arr[n-1];
        fmin(arr,n-1);
        }
    }
}
