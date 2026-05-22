//Programt to find out if a string is unique
import java.util.Scanner;
public class ProgS4
{
    String s="";
    public static void main(String args[])
    {
        ProgS4 obj= new ProgS4();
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
       boolean b=true;
       for (int i=0; i<s.length()-1;i++)
       {
           for (int j=i+1;j<s.length();j++)
           {
               if (s.charAt(i)==s.charAt(j))
               {
                   b=false;
                }
            }
        }
        
       if (b==true)
       System.out.println("Unique String");
       else
       System.out.println("Not a Unique String");
    }
}

