import java.util.Scanner;
public class year {
    public static void main(String[] args)
    {
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter your to check leap year or not:");
      int Year=sc.nextInt();
      if((Year%100==0 && Year%400==0)||Year%4==0)
        System.out.println("The given "+Year+" is a leap year");
      else
        System.out.println("The given "+Year+" is not a leap year");
    sc.close();

    }
}
