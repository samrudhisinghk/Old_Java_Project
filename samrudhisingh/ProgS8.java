//Program to remove all the vowels from a string
import java.util.Scanner;
public class ProgS8
{
    String st="";
        public static void main (String args[])
    {
        ProgS8 obj=new ProgS8();
        obj.input();
        obj.determine();
          }
    public void input()
          {
              Scanner sc=new Scanner(System.in);
              System.out.println("Enter a string");
              st=sc.nextLine();
              st=st.toUpperCase();
              sc.close();
            }
    public void determine()
            {
               String temp="";
                int count=0;
                for (int i=0;i<st.length();i++)
                {
                    char ch=st.charAt(i);
                    if (ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U');
                    else
                    {
                        temp+=ch;
                    count++;
                }
                                           }
                System.out.println(temp);
        }
    }