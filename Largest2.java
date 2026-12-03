import java.util.Scanner;
public class Largest2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value for A:");
        int A=sc.nextInt();
        System.out.println("Enter the value for B:");
        int B=sc.nextInt();
        String res=(A>B)?"The value of A is greater.":"The value of B is greater.";
        System.out.println(res);
    }
    
}
