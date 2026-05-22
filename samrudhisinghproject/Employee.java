//Program to understand inheritance.
public class Employee 
{
    int salary;
    Employee(int salary) 
    {
        this.salary = salary;
    }
    public void work() 
    {
        System.out.println("The employee is working");
    }
    public int getSalary() 
    {
        return salary;
    }
}


