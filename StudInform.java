import java.util.Scanner;
public class StudInform {
    public static void getdetails()
    {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter name:");
        String name=sc.nextLine();
        System.out.println("Enter register number:");
        long reg=sc.nextLong();
        System.out.println("Enter cgpa:");
        double cgpa=sc.nextDouble();
        System.out.println("Enter Your age:");
        short age=sc.nextShort();
      
            System.out.println("--------Student Details--------");
            System.out.println("name:"+name);
            System.out.println("register number:"+reg);
            System.out.println("CGPA:"+cgpa);
            System.out.println("age:"+age);
            sc.close();
    }
    public static void main(String[] args) {
        getdetails();
    }
    
}
