//Program to reverse a String
import java.util.Scanner;
public class ProgR4
{
   String s="";
   static int l=0;
   public static void main (String args[])
   {
       Scanner sc=new Scanner(System.in);
       ProgR4 obj=new ProgR4();
       System.out.println("Enter a word");
       String st=sc.next();
       sc.close();
       l=st.length();
       String res=obj.rev(st);
       System.out.println("The reversed string is "+res);
    }
   public String rev(String x)
   {
       
       if (l==1)
       return x;
       else 
       {
         
       }
    }

    }
