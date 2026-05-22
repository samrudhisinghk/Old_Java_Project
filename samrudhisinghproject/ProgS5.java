//Program to count the number of words and letters present in a sentence
import java.util.Scanner;
public class ProgS5
{
    String st="";
    public static void main(String args[])
    {
        ProgS5 obj= new ProgS5();
        obj.input();
        obj.determine();
    }

    public void input ()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter a sentence");
        st=sc.nextLine();
    }

    public void determine ()
    {
        Scanner in= new Scanner (st);
        int words=0,letts=0;
        while (in.hasNext())
        {
            String temp=in.next();
            words++;
            for (int i=0;i<temp.length();i++)
            letts++;
                   }
        System.out.println("The number of words is "+words+" and number of letters is "+letts);
    }
}
