import java.util.Scanner;
public class Countdig {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int org=sc.nextInt();
        int temp=org;
        int count=0;
        while(temp>0)
        {
            int digit=temp%10;
            count++;
            temp=temp/10;
        }
        System.out.println("The count of the given number "+org +" is:"+count);
        sc.close();
    }
}
