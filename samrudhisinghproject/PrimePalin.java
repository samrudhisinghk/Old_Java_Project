//Program to find prime palindromes in a range using recursion
    import java.util.Scanner; 
public class PrimePalin {
    public static boolean isPrime(int a)
    {
        int flag=0; 
        int m=a;
        for(int i=2;i<m;i++)
        {
            if(m%i==0)
            {
                flag=1; 
                break;
            }    
        }
        if(flag==1)
                return false; 
        else
        return true;
    }
    public static boolean isPalin(int b)
    {        
        int rev=0;
        int n =b; int p=b;
        while(n>0)
        {
            rev=(rev*10)+(n%10);       
            n/=10;
        }
        if(rev==p)
            return true; 
        return false;
    }
    public static void main(){ 
        Scanner sc= new Scanner(System.in); 
        System.out.print("Lower range M= ");
        int M=sc.nextInt();
        System.out.print("Higher range N= ");
        int N=sc.nextInt();
        sc.close();
        int freq=0;
        if(M>N)
            System.out.println("Incorrect Input"); 
        
        else
        {
            System.out.println("The prime palindromes are:");
            for(int i=M;i<=N;i++)
            { 
                if(isPrime(i)&&isPalin(i))
                {
                    System.out.print(i+"\t");
                    freq++; 
                }
            }
            System.out.println("\nFrequency of prime palindrome integers: "+freq);
        }
    }
}