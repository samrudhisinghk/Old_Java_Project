//Program to convert decimal number to binary using recursion
import java.util.Scanner;
public class ProgR3
{
       public static void main(String args[])
    {
        ProgR3 obj=new ProgR3();
        System.out.println("Enter a decimal number");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        sc.close();
        int res=obj.recur(a);
        System.out.println("The number in binary is "+res);
    }
 
    public int recur(int n)
    {
        if (n==1)
            return 1;
        
        else if(n==0)
        {
            return 0;
        }
        else 
        {
            return recur(n/2)*10+n%2;
        }
    }
}
