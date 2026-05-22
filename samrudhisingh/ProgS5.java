//Program to find intialisation of a sentence
import java.util.Scanner;
public class ProgS5
{
    String st="";
    String ins="";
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
            ins=ins.concat(Character.toString(temp.charAt(0)));
            words++;
            for (int i=0;i<temp.length();i++)
            letts++;
                   }
        System.out.println("The initialism is "+ins);
        System.out.println("The number of words is "+words+" and number of letters is "+letts);
    }
}
