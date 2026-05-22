//Program to reverse a string using recursion
import java.util.Scanner;
public class ProgR4
{
   String s="";
   static int l=0;
   public static void main (String args[])
   {
       Scanner sc=new Scanner(System.in);
       ProgR4 obj=new ProgR4();
       System.out.println();
       System.out.println("Enter a word");
       String st=sc.next();
       sc.close();
       l=st.length();
       String res=obj.rev(st);
       
    }
   public String rev(String x)
   {
       if (l==0)
       return x;
       else
       {
           String y=x.substring(l-1,l);
           System.out.print(y);
           rev(x.substring(0,l--));
           return y;
        }
    }

    }
