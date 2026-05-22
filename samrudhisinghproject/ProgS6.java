//Program to print the words in a sentence that have double letter sequences in them
import java.util.Scanner;
public class ProgS6
{
    String s="";
    public static void main(String args[])
    {
        ProgS6 obj= new ProgS6();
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
        Scanner in= new Scanner (s);
        String st[]=new String [20];
        int counter=0;
        while (in.hasNext())
        {
            String temp=in.next();
            for (int i=0;i<temp.length()-1;i++)
            {
               if(temp.charAt(i)==temp.charAt(i+1))
               {
                st[counter]=temp;
                 counter++;
            }
            }
                   }
        
        for (int i=0;i<counter;i++)
            {
                                System.out.println(st[i]);
            }
        System.out.println("The number is "+counter);
    }
}

   
