import java.util.Scanner;
public class Exception {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values for a and b:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        try{
            int c=a/b;
            System.out.println("result:"+c);
        }
        catch(ArithmeticException e)
        {
            System.out.println("The number cannot divides by zero");
        }
        finally
        {
            System.out.println("Program completed");
        }
        sc.close();
    }
    
}
