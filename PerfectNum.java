import java.util.Scanner;
public class PerfectNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        int org=n;
        int sum=0;
        for(int i=1;i<=n;i++)
        {
            if(i%n==0)
            {
               sum+=i;
            }
        }
        //System.out.println(sum);
       if(sum==org)
            System.out.println("The given number "+org +" is an Perfect Number");
        else
            System.out.println("The given number "+org +" is not an Perfect Number");
        sc.close(); 
    }
}
