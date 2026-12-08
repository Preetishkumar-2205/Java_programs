import java.util.Scanner;
public class Armstrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int org=sc.nextInt();
        int temp=org;
        int sum=0;
        int count=0;
        int n=org;
        while(n>0)
        {
            count++;
            n=n/10;
        }
        while(temp>0)
        {
            int Holder=temp%10;
            sum=sum+(int)Math.pow(Holder,count);
            temp=temp/10;
        }
        if(sum==org)
            System.out.println("The given number "+org +" is an Armstrong Number");
        else
            System.out.println("The given number "+org +" is not an Armstrong Number");
        sc.close();        
    }
    
}
