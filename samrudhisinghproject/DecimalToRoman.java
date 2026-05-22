//Program to convert a decimal number to its roman equivalent
import java.util.*;
class DecimalToRoman {
    public static String toRoman(int num)
    {
        String m[] = { "", "M", "MM", "MMM" };
        String c[] = { "", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM" };
        String x[] = { "", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC" };
        String i[] = { "", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX" };
        String th = m[num / 1000];
        String h = c[(num % 1000) / 100];
        String t = x[(num % 100) / 10];
        String o = i[num % 10];
        String result = th + h + t + o;
        return result;
    }

    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        sc.close();
        System.out.println("Roman number equivalent: " + toRoman(n));
    }
}