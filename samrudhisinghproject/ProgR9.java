//Program to find the reverse of a string using recursion!
import java.util.Scanner;
public class ProgR9
{
    String st;
    String rev;
    ProgR9()
    {
        st="";
        rev="";
    }

    void accept()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter a String");
        st=sc.next();
        sc.close();
    }

    String palin (String x,int l)
    { 
       if (l==0)
        return rev;
        else
        {
           char c=x.charAt(l-1);
           rev=rev+c;
           palin(x,l-1);
           return rev;
        }
    }
    
    void check()
    {
        String res=palin(st,st.length());
        if (res.equals(st))
        System.out.println("This is a palindrome");
        else 
        System.out.println("This is not a palindrome.\nThe reverse is "+res);
     }
     
     public static void main(String args [])
     {
         ProgR9 obj= new ProgR9();
         obj.accept();
         obj.check();
     }
}
