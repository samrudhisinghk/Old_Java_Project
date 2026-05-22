//Question RecFact
import java.util.Scanner;
public class Recfact
{
    int r;
    int n;
    Recfact()
    {   n=0;
        r=0;
    }

    public void readNum()
    {
        System.out.println("Enter two numbers");
        Scanner sc=new Scanner(System.in);
        r=sc.nextInt();
        n=sc.nextInt();
        sc.close();
    }

    public int factorial (int x)
    {
        int fac=1;
        for (int i=1;i<=x;i++)
        {
            fac*=i;
        }
        return fac;
    }

    public void factseries ()
    {
        Recfact obj2= new Recfact();
        int temp=n-r;
        temp=obj2.factorial(temp);
        n=obj2.factorial(n);
        r=obj2.factorial(r);
        double req=n/(r*temp);
        System.out.println("The required calculation is "+req);
    }

    public static void main(String args[])
    {
        Recfact obj1= new Recfact();
        obj1.readNum();
        obj1.factseries();
    }
}
