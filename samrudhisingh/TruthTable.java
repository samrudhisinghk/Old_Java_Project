//Program to write the truth table for conjunction, disjunction, conditional and biconditional
public class TruthTable
{
    
    public static void main(String args[])
    {
        TruthTable obj= new TruthTable();
        System.out.println("a\tb");
        
        obj.conj();
        
    }
    public void conj()
    {
        for (int i=0; i<2; i++)
        {
            for (int j=0; j<=i;j++)
            {
                System.out.println(i+"\t"+j);
                if (j==1)
                {
                if (i==j)
                System.out.print("1");
                }
                else
                System.out.print("0");
            }
            System.out.println();
        }
    }
}
