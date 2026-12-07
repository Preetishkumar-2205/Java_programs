import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int org=sc.nextInt();
        int temp=org;
        int reverse=0;
        while(temp>0)
        {
            int digit=temp%10;
            reverse=reverse*10+digit;
            temp=temp/10;
        }
        if(org==reverse)
            System.out.println("The given number "+org +" is a Palindrome Number");
        else
            System.out.println("The given number "+org +" is not a Palindrome Number");
        sc.close();
    }

    
}
