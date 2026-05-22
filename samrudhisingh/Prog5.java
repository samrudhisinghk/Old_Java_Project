/**
Program for sorting a dda
 */
import java.util.Scanner;
public class Prog5
{
    static int a[][]=new int [2][2];
    static Scanner sc=new Scanner(System.in);
    public static void main(String args[])
    {
        sorting s=new sorting();
        System.out.println("Enter your 4 elements");
        int b[]=new int[4];
        int counter=0;
        for (int i=0; i<2;i++)
        { 
            for (int j=0; j<2;j++)
            {
                a[i][j]=sc.nextInt();
                b[counter]=a[i][j];
                counter++;
            }
        }

        for (int i=0; i<2;i++)
        { 
            for (int j=0; j<2;j++)
            {
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }

        for (int i=0; i<3;i++)
        {
            for (int j=i+1; j<4;j++)
            {
                if (b[i]>b[j])
                {
                    int temp=b[j];
                    b[j]=b[i];
                    b[i]=temp;
                }
            }

        }
        int c=0;
        for (int i=0; i<2;i++)
        {
            for (int j=0; j<2;j++,c++)
            {
                b[c]=a[i][j];
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }

    }
}
