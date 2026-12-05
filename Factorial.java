import java.util.Scanner;
public class Factorial {
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number:");
    int n=sc.nextInt();
    int product=1;
    for(int i=n;i>=1;i--)
    {
        product*=i;
    }
    System.out.println("The Factorial of the given number "+n +" is:"+product);
    sc.close();
 }  
}
