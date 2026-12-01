import java.util.Scanner;
public class SimpleIntrest {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the principle amount:"); 
    int principle=sc.nextInt();
    System.out.println("Enter the rate percentage:");
    int rate=sc.nextInt();
    System.out.println("Enter the time given for the amount:");
    int time=sc.nextInt();
    int si=(principle*rate*time)/100;
    System.out.println("Simple intrest for the given amount:"+si);
}   
}
