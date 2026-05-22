//Piglatin
import java.util.Scanner;
public class ProgS7
{
    String txt;
    int len;
    ProgS7()
    {
        txt="";
        len=0;
    }
    public static void main(String args[])
    {
        ProgS7 obj=new ProgS7();
        obj.readString();
        obj.convert();
        obj.consonant();
    }
    public void readString()
    {
         System.out.println("Enter a word in uppercase");
         Scanner sc=new Scanner (System.in);
         txt=sc.next();
         sc.close();
    }
    public void convert()
    {
        len=txt.length();
        int count=0;
         for (int i=0;i<len;i++)
        {
            char ch=txt.charAt(i);
            if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
            { 
                count=i;
                break;
        }
    }
         String temp=txt.substring(count,len)+txt.substring(0,count)+"AY";
          System.out.println("The piglatin form of the word is "+temp);
    }

    
    public void consonant()
    {
        len=txt.length();
        int c=0;
        for (int i=0;i<len;i++)
        {
            char ch=txt.charAt(i);
            if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
            c++;
        }
        c=len-c;
        System.out.println("No. of consonants is "+c);
    }
}
