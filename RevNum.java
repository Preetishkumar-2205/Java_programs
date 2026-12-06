import java.util.Scanner;
public class RevNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int org=sc.nextInt();
        int temp=org;
        int rev=0;
        while(temp>0)
        {
            int digit=temp%10;
            rev=rev*10+digit;
            temp=temp/10;
        }
        System.out.println("The reverse of the given number "+org +" is:" +rev);
        sc.close();
    }
    
}
