//Program to print a funky dda pattern!
import java.util.Scanner;
public class Prog13
{
    public static void main(String args [])
    {
        System.out.println("Enter three characters");
        Scanner sc= new Scanner (System.in);
        char c1=sc.next().charAt(0);
        char c2=sc.next().charAt(0);
        char c3=sc.next().charAt(0);
        sc.close();
        char c[][]=new char [3][3];
        int j1=0;
        int j2=2;
        for(int i=0;i<3;i++)
        {
            for(int i2=0;i2<3;i2++)
            {
                if (i==i2)
                    c[i][i2]=c1;
            }
        }
        while (j1<3)
        {
            c[j1][j2]=c1;
            j1++;
            j2--;
        }
        for (int i=0; i<3;i++)
        {
            for (int j=1; j<2;j++)
            {
                if(c[i][j]!=c1)
                c[i][j]=c2;
            }
        }
        for (int i=0; i<3;i++)
        {
            for (int j=1; j<2;j++)
            {
                if(c[j][i]!=c1)
                c[j][i]=c3;
            }
        }
        for (int i=0; i<3; i++)
        {
            for (int j=0; j<3;j++)
            {
                System.out.print(c[i][j]+"\t");
            }
            System.out.println();              
        }
    }
}
