//Programt to find out if a string is a panagram or not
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
        System.out.println("Enter a sentence");
        Scanner sc=new Scanner(System.in);
        s=sc.nextLine();
    }
    public void determine()
    {
        boolean b=true;
        s=s.toUpperCase();
        Scanner in= new Scanner (s);
        for (int i=65; i<=90;i++)
        {
            char ch=(char) i;
            if(s.indexOf(ch)==-1&&ch!=' ')
            {
                b=false;
            }
        }
        
        if (b==true)
            System.out.println("String is panagram");
        else
            System.out.println("String is not a panagram");
    }
}

