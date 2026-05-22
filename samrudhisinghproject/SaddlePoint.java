//Program to find the saddlepoint,the element that is the largest element in its column and the smallest element in its row of a matrix
import java.util.Scanner;
    public class SaddlePoint
    {
        public static void main(String args[])
        {
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter 16 numbers");
            
                int a[][]=new int[4][4];
                for(int i=0;i<4;i++)
                {
                    for(int j=0;j<4;j++)
                        a[i][j]=sc.nextInt();
                }
            sc.close();
                int min,max,f=0;
                for(int i=0;i<4;i++)
                {
                    min=a[i][0];
                    int p=0;
                    for(int j=0;j<4;j++)
                    {
                        if(a[i][j]<min)
                        {
                            min=a[i][j];
                            p=j;
                        }
                    }
                    max=a[0][p];
                    for(int j=0;j<4;j++)
                    {
                        if(a[j][p]>max)
                            max=a[j][p];
                    }
                    if(max==min)
                    {
                        System.out.println("SADDLE POINT = "+max+" ("+i+", " +p+")");
                        f=1;
                        break;
                    }
                }
                if(f==0)
                    System.out.println("NO SADDLE POINT ");
            
                else
                System.out.println("INVALID ORDER ");
        }
    }
