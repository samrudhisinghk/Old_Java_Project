//Program to check if a sring is special and a palindrome or just specisl
import java.util.Scanner;
public class ProgS1
{
    String s="";
    public static void main(String args[])
    {
        ProgS1 obj= new ProgS1();
        obj.input();
        obj.determine();
    }
    public void input ()
    {
        System.out.println("Enter a word");
        Scanner sc=new Scanner(System.in);
        s=sc.next();
    }
    public void determine()
    {
        String l= Character.toString(s.charAt(0));
        if(s.endsWith(l)==true)
        System.out.println("The string is special");
        int n=s.length();
        String temp="";
        n=n-1;
        for (int i=n; i>=0; i--)
        {
            String t= Character.toString(s.charAt(i));
           temp+=t;
        }
        
        if (temp.equals(s)==true)
        System.out.println("The string is also a palindrome");
    }
}
