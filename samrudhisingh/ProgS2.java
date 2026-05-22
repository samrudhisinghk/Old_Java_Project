//Program to replace Blue in a particular sentence with Red
import java.util.Scanner;
public class ProgS2
{
    String st="Blue bottle is in the Blue bag on the Blue carpet";
    public static void main(String args[])
    {
       Scanner sc=new Scanner (System.in);
       ProgS2 obj= new ProgS2 ();
       System.out.println("1.Easy way or 2.Needlessly complicated way");
       byte b=sc.nextByte();
       if (b==1)
       obj.easy();
       else if (b==2)
       obj.needlesslycomplicated();
       else 
       {
           System.out.println("Invalid input");
        }
    }
    public void easy()
    {
        st=st.replace("Blue","Red");
        System.out.println("The new string is "+st);
    }
     public void needlesslycomplicated()
    {
        String temp="";
        Scanner in= new Scanner(st);
        while (in.hasNext())
        {
            String s1=in.next();
            if (s1.equals("Blue"))
            s1="Red";
             temp+=s1+" " ; 
        }
         System.out.println("The new string is "+temp);
    }
}
