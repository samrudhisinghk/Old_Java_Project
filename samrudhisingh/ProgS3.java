//Program to find intialisation of a sentence
import java.util.Scanner;
public class ProgS3
{
    String st="";
    public static void main(String args[])
    {
        ProgS3 obj= new ProgS3();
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
        String ne="";
        while (in.hasNext())
        {
            String temp= Character.toString(in.next().charAt(0));
            ne+=temp;
        }
        System.out.println("The initialisation is "+ne);
    }
}
