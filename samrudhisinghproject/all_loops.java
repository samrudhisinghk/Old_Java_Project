//Program to check if a number is pronic, primeadam and automorphic or just one or two
import java.util.Scanner;
public class all_loops
{
    static Scanner sc= new Scanner (System.in);
    static int n=0;
    public static void main(String args[])
    {
        System.out.println("Enter your number ");
        n=sc.nextInt();
        boolean b=false;
            b= pronic();
        System.out.println(n+" is "+b+"  for pronic condition");   
        b= primeadam1();
         System.out.println(n+" is "+b+"  for primeadam condition");
            b= auto();
            System.out.println(n+" is "+b+"  for automorphic condition");
        
       
    }

    static boolean pronic()
    {
        boolean x=false;
        for(int i=1;i<n-1;i++)
        {
            if (i*(i+1)==n)
            {
                x=true;
                break;
            }
        }
        return x;
    }

    static boolean primeadam1()
    {
        boolean x=false;
        int num=n;
        if (num<0)
        {
            System.out.println("Invalid input");
            return false;
        }
       
        for(int i=2;i<n;i++)
        {
            if (n%i==0)
            {
                return false;
            }
        }
       int counter=0;
        int num2=0;
       while(num!=0)
            {
                num=num/10;
                counter++;
            }
            int c=counter;
            int y=num;
         while(c!=0)//gives reverse of n
            {
                int temp=y%10;
                num2+=temp*(Math.pow(10,c));
                c--;
            }
            y=n*n;
            int r=0;
        while(y!=0)
            {
                y=y/10;
               r++;
            }
            int num3=0;
            int z=n*n;
        while(r!=0)//gives reverse of n^2
            {
                int temp=z%10;
                num3+=temp*(Math.pow(10,r));
                r--;
                z=z/10;
            }
        
        if ((num2*num2)==num3)
         x=true;
         return true;
    }

    static boolean auto()
    {
        boolean x=false;
        if (n<100||n>999)
        {
            System.out.println("Invalid input");
           return false;
        }
        int sq=n*n;
        if(sq%100==n)
            x=true;
            return x;
    }

}