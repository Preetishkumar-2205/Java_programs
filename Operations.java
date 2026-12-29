import java.util.*;
public class Operations {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 2 values for a and b:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        //arithmetic op
        System.out.println("Addition:"+(a+b));
        System.out.println("Subtraction:"+(a-b));
        System.out.println("Multiplication:"+(a*b));
        System.out.println("Division:"+(a/b));
        System.out.println("Modulus:"+(a%b));
        System.out.println("Exponent:"+((int)Math.pow(a,b)));
        //relational op
        System.out.println("Greater than:"+(a>b));
        System.out.println("Less than:"+(a<b));
        System.out.println("Greater than or equal to:"+(a>=b));
        System.out.println("Less than or equal to:"+(a<=b));
        System.out.println("Compare:"+(a==b));
        System.out.println("Not equals to:"+(a!=b));
        //logical op
         System.out.println("Logival AND:"+(a>0 && b>0));
        System.out.println("Logical OR:"+(a>b || b>a));
        System.out.println("Logical NOT:"+(!(b>a)));
        System.out.println("Logical XOR:"+(a>0 ^ b==a));
        //Ternary op
        int res=(a>b)?a:b;
        System.out.println("Ternary operator:"+res);
        //Bitwise op
        System.out.println("Left shift:"+(a<<1));
        System.out.println("Right shift:"+(a>>1));
        System.out.println("Three Right shift:"+(a>>>1));
        //Increment
        int r=++a;
        System.out.println("Pre Increment:"+r);
        int s=b++;
        System.out.println("Post Increment:"+s);
        //Decrement
        int c=--a;
        System.out.println("Pre Decrement:"+c);
        int d=b--;
        System.out.println("Post Decrement:"+d);

        sc.close();
    }
    
}
