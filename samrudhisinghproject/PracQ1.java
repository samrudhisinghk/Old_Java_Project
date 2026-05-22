//Program to print the words beginning with vowels in a given paragraph
import java.util.Scanner;
public class PracQ1

{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter a paragraph of 5 sentences.");
        String s[]=new String [5];
        String st[]= new String [15];
        int count=0;
        for (int i=0;i<5;i++)
        {
            s[i]=sc.nextLine();
            char temp=s[i].charAt(s[i].length()-1);
            if (temp==','||temp=='.'||temp=='?'||temp=='!')
            {
                Scanner sca= new Scanner(s[i]);
                while (sca.hasNext())
                {
                    String t=sca.next();
                    switch (t.toUpperCase().charAt(0))
                    {
                        case 'A':
                        case 'E':
                        case 'I':
                        case 'O':
                        case 'U':
                        st[count]=t;
                        count++;
                    }
                }
                sca.close();
               
            }
             
            else 
            {
                System.out.println("The sentence is invalid");
                System.exit(0);
            }
        }
         
         for (int j=0;j<count;j++)
             System.out.println(st[j]);
    }
}
       
