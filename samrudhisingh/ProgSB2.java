//Program to remove all the vowels from a string
import java.util.Scanner;
public class ProgSB2
{
    String st="";
    public static void main (String args[])
    {
        ProgSB2 obj=new ProgSB2();
        obj.input();
        obj.determine();
    }

    public void input()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string in uppercase");
        st=sc.nextLine();
        sc.close();
    }

    public void determine()
    {
        StringBuffer SB=new StringBuffer(st);
        SB.setLength(st.length());
               for (int i=0;i<st.length()-1;i++)
        {
            char ca=SB.charAt(i);
            if (ca=='A'||ca=='E'||ca=='I'||ca=='O'||ca=='U')
                SB.delete(i,i+1);
        }
        System.out.println(SB);
    }
}