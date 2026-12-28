import java.util.Scanner;
public class celfah {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter temperature in celsius:");
        double cel=sc.nextInt();
        double fah=((cel*9)/5)+32;
        System.out.println("The temperature in fahrenheit is:"+fah);
        sc.close();
    }
    
}
