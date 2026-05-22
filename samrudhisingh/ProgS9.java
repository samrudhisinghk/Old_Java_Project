//Program to translate words to Verlan
import java.util.Scanner;
public class ProgS9
{
   public static void main(String args[])
   {
       System.out.println("Entrez votre mot");
       Scanner sc= new Scanner (System.in);
       String s=sc.next();
       sc.close();
       String temp=s.substring(s.length()/2,s.length())+s.substring(0,s.length()/2);
       System.out.println("En verlan, le mot est "+temp);
    }
}
