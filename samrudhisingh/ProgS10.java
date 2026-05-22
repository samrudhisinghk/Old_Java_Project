//Happy word program 
import java.util.Scanner;
public class ProgS10
{
    String s="";
    int hap=0;
    public static void main (String args[])
    {
        ProgS10 obj=new ProgS10();
        obj.input();
        obj.determine();
        obj.display();
    }

    public void input()
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a word");
        s=sc.next();
        s=s.toUpperCase();
    }

    public void determine()
    { 
        int l= s.length();
        String t="";
        for (int i=0;i<l;i++)
        {
            int temp=((int)s.charAt(i))-64;
            t+=Integer.toString(temp);
        }
        System.out.println(t);
        int h=Integer.valueOf(t);
        while(h>0)
        {
            int temp=h%10;
            hap+=temp*temp;
            h=h/10;
            if (h/10==0&&hap/10>0)
            h=hap;
            else 
            break;
           }
        
       }
       public void display()
    { 
        if (hap==1)
        System.out.println("This is a happy word");
        else 
        System.out.println("This is not a happy word");
    }
}
