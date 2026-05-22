import java.util.Scanner;
public class Circle extends Shape 
{
    double radius;
    public Circle(double radius) 
    {
        this.radius = radius;
    }
        public double getPerimeter() 
        {
        return 2 * Math.PI * radius;
    }
    public double getArea() {
        return Math.PI * radius * radius;
    }
    public static void main(String[] args) 
    {
        System.out.println("Enter radius of circle");
        Scanner sc=new Scanner (System.in);
        double r=sc.nextDouble();
        Circle c1 = new Circle(r);
        System.out.println("Perimeter: " + c1.getPerimeter());
        System.out.println("Area: " + c1.getArea());
    }
}