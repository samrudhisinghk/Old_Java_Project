//Program for all loop programs
import java.util.Scanner;
public class all_loops
{
    static Scanner sc= new Scanner (System.in);
    static int n=0;
    public static void main(String args[])
    {
        System.out.println("Enter your choice for checking\n 1.PRIME 2.PRONIC 3.PRIMEADAM 4.PALINDROME 5.ARMSTRONG 6.SPECIAL 7.AUTOMORPHIC 8.MAGIC ");
        int m=sc.nextInt();
        System.out.println("Enter your number ");
        n=sc.nextInt();
        boolean b=false;
        switch (m)
        {
            case 1:
            b=prime();
            break;
            case 2:
            b= pronic();
            break;
            case 3:
            b= primeadam1();
            break;
            case 4:
            b=pal();
            break;
            case 5:
            b=Arms();
            break;
            case 6:
            b= spec();
            break;
            case 7:
            b= auto();
            break;
            case 8:
            b=magic();
            break;
        }
       
        System.out.println(n+" is "+b+" for the above condition");
    }

    static boolean prime()
    {
        boolean x=true;
        for(int i=2;i<n;i++)
        {
            if (n%i==0)
            {
                x=false;
                break;
            }
        }
        return x;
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

    static boolean pal()
    {
        boolean x=false;
        int z=n;
        int counter=0;
        while(z!=0)
        {
            z=z/10;
            counter++;
        }
        int y=n;
        int num=0;
        for (;y!=0;)
        {
            int temp=y%10;
            num+=temp*(Math.pow(10,counter));
            y=y/10;
            counter--;
        }
        System.out.println("The entered nuumber is "+n+"\n The reverse of the number is "+0);
        if (num==n)
        {
            x=true;
        }
        return x;
    }

    static boolean Arms()
    {
        int y=n;
        int sum=0;
        boolean x=false;
        for(;y!=0;)
        {           
            int temp=y%10;
            sum+=(Math.pow(temp,3));
            y=y/10;
        }
        if (sum==n)
            x=true;
        return x;
    }

    static boolean spec()
    {
        int y=n;
        int sum=0;
        boolean x=false;
        for(;y!=0;)
        {           
            int temp=y%10;
            int num=1;
            for(int i=1;i<=temp;i++)
            {
                num*=i;
            }
            sum+=num;
            y=y/10;
        }
        if (sum==n)
            x=true;
        return x;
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

    static boolean magic()
    {
        int y=n;
        int num=0;
        boolean x=false;
        for (;y!=0;)
        {
            int temp=y%10;
            num+=temp;
            y=y/10;
            if (y==0)
                y=num;
                if (y==1)
                break;
        }
        if (y==1)
        x=true;
        return x;
       
    }
}