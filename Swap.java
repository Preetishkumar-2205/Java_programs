import java.util.Scanner;
public class Swap
{
    public static void main(String[] args)
    {
     Scanner sc=new Scanner(System.in);
     System.out.println("value of a:");
     int a=sc.nextInt();
     System.out.println("value of b:");
     int b=sc.nextInt();
     System.out.println("swap the values of a and b:");
     int temp =a;
     a=b;
     b=temp;
     System.out.println(a);
     System.out.println(b);
    }
}
