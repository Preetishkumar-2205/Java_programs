import java.util.Scanner;
public class SumofDig {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int org=sc.nextInt();
        int temp=org;
        int sum=0;
        while(temp>0)
        {
            int dig=temp%10;
            sum+=dig;
            temp=temp/10;
        }
        System.out.println("The sum of the given number "+org +" is:"+sum);
        sc.close();
    }
    
}
