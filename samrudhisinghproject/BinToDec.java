//Program to convert binary number to decimal.
import java.util.Scanner;
public class BinToDec
{
    int n=0;
    public static void main (String args[])
    {
        BinToDec obj= new BinToDec();
        obj.input();
        obj.determine();
        obj.display();
    }

    public void input()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("PLEASE enter a binary number");
        n=sc.nextInt();
    }

    public void determine()
    {
        int b=n;
        n=0;
       for (int i=0; b>0 ;i++)
       {
           int temp=b%10;
           n+=temp*(int)Math.pow(2,i);
           b=b/10;
        }
            }

    public void display()
    {
        System.out.println("the number is  "+n);
    }  

    }

