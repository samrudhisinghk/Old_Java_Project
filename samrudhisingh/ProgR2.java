//Program to count no. of digits in a num
import java.util.Scanner;
public class ProgR2
{
    int count=0;
   public static void main(String args[])
   {
       Scanner sc=new Scanner (System.in);
       System.out.println("Enter a number...any number");
       int a=sc.nextInt();
       sc.close();
       ProgR2 obj=new ProgR2();
       int res=obj.recur(a);
       System.out.println("The number of digits is "+res);
    }
    public int recur(int n)
    {
        if (n==0)
        return 1;
        else
        {
          count++;
          recur(n/10);
          return count;
        }
        
    }
}
