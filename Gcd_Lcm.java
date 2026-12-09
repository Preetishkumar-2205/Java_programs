import java.util.Scanner;
public class Gcd_Lcm {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two values to check GCD and LCM:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int gcd=1;
        for(int i=1;i<=a && i<=b;i++)
        {
            if(a%i==0 && b%i==0)
            {
                gcd=i;
            }
        }
        System.out.println("The GCD for the given "+a +" and " +b +" is:" +gcd);
        int lcm=(a*b)/gcd;
        System.out.println("The LCM for the given "+a +" and " +b +" is:"+lcm);
        sc.close();
    }
    
}
