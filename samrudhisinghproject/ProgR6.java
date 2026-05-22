//Program to check if a number is a desarium number or not
import java.util.Scanner;
 class ProgR6
{
     public static void main (String args[])
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number");
        int a=sc.nextInt();
        sc.close();
        String s =Integer.toString(a);
        int res=des(a,s.length());
        if (res==a)
        System.out.println("The number is a desarium number");
        else
        System.out.println("The number is NOT a desarium number");
    }
    public static int des(int x,int l)
    {
        if (x<10)
        return 1;
        else
        return ((int)Math.pow(x%10,l)+des(x/10,l-1));
    }
}
