import java.util.*;
public class Number
{
  public staic void main (String args[])
  {
    Scanner sc = new Scanner(System.in);
    double a, b;
    System.out.println("Enter your first number");
    a= sc.nextDouble();
    System.out.println("Enter your second number");
    b= sc.nextDouble();
    if a>b
      System.out.println(a+ "is bigger than the second number");
    else b>a
      System.out.println(b+ "is bigger than the first number");
  }
}
