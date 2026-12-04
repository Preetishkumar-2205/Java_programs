import java.util.Scanner;
public class MultiTable {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number for multilplication table:");
        int n=sc.nextInt();
        System.out.println("Multiplication table of "+n+":");
        for(int i=1;i<=10;i++)
            System.err.println(+n+" * "+i+" = "+(n*i) );
        sc.close();
    }
}
