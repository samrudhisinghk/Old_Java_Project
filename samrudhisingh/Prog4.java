//Symmetric matrix
import java.util.Scanner;
public class Prog4
{
  public static void main(String args[])
  {
     Scanner sc= new Scanner (System.in);
     int a[][]=new int[3][3];
     System.out.println("enter 9 elements");
     for(int i=0;i<3;i++)
     {
         for(int i2=0;i2<3;i2++)
         {
             a[i][i2]=sc.nextInt();
          }
     }
     int symcheck=0;
     for(int i=0;i<2;i++)
     {
         for(int i2=0;i2<2;i2++)
         {
             if(a[i][12]==a[i2][i])
             symcheck++;
          }
     }
     if(symcheck==9)
           System.out.println("The matrix is a symmetric matrix");
     
    }
}
