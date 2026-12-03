import java.util.Scanner;
public class Largest3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value for A:");
        int A=sc.nextInt();
        System.out.println("Enter the value for B:");
        int B=sc.nextInt();
        System.out.println("Enter the value for C:");
        int C=sc.nextInt();
       // String res=(A>B)?(A>C)?"The value of A is greater.":"The value of C is greater":(B>C)?"The value of B is greater.":"The value of C is greater.";
       if((A>0) && (B>0) && (C>0))
       {
        if(A==B)
            System.out.println("The value of A and B are equal.");
        else if(B==C)
            System.out.println("The value of B and C are equal.");
        else if(A==C)
            System.out.println("The value of A and C are equal.");
        else if((A>B)&&(A>C))
            System.out.println("The value of A is greater.");
        else if((B>A)&&(B>C))
            System.out.println("The value of B is greater.");
        else if((C>A)&&(C>B))
            System.out.println("The value of C is greater.");
        else
            System.out.println("The value of A,B,C all are equal.");
    }
    }
}
