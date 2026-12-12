import java.util.Scanner;
public class Methods
{
   public static int sum(int a,int b)
   {
    return a+b;
   } 
   public static int sum(int a,int b,int c)
   {
    return a+b+c;
   }
   public static int square(int a)
   {
    return (int)Math.pow(a,2);
   }
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter three values:");
    int a=sc.nextInt();
    int b=sc.nextInt();
    int c=sc.nextInt();
    System.out.println("Methods value:");
    System.out.println(sum(a, b));
    System.out.println(sum(a,b,c));
    System.out.println(square(a));
    
     sc.close();
   }

}
