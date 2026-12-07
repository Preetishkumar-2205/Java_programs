import java.util.Scanner;
public class PrimeNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        boolean prime=true;
        if(n<=1)
        {
            prime=false;
        }
        for(int i=2;i<n;i++)
        {
            if(n%i==0)
            {
                prime=false;
                break;
            }
        }
        if(prime)
            System.out.println("The given number "+n +" is prime number");
        else
            System.out.println("The given number "+n +" is not a prime number");
         
        sc.close();
    }
}
