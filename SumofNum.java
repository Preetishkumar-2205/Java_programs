import java.util.Scanner;
public class SumofN {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        int sum=0;
        for(int i=n-1;i>=1;i--)
        {
            sum+=i;
        }
        System.out.println("The sum of first natural number of  "+n +" is: "+sum);

        sc.close();
    }
    
}
