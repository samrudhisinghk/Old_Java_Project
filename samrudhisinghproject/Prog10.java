//Program to fill a spiral matrix columnwise from outward inwards with 3 numbers 
public class Prog10
{
         public static void main(String args[])
    {
        int a[][]=new int [4][4];
        int r1=0,r2=3,c1=0,c2=3;
        int k=0;
        while (k<16)
        {
            for (int i=c1;i<=c2;i++)
            {
                a[i][c2]=k;
                k++;
            }
            for(int i=r2-1;i>=r1;i--)
            {
                a[r2][i]=k;
                k++;
            }
            for (int i=c2-1;i>=c1+1;i--)
            {
                a[i][c1]=k;
                k++;
            }
            for (int i=r1;i<r2;i++)
            {
                a[r1][i]=k;
                k++;
            }
            r1++;
            c1++;
            r2--;
            c2--;
        }
        for (int i=0;i<4;i++)
        {
            for (int j=0;j<4;j++)
                System.out.print(a[i][j]+"\t");
            System.out.println();
        }
    }
}

