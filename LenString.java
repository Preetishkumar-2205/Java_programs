import java.util.Scanner;
public class LenString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enetr the String:");
        String n=sc.nextLine();
        int length=n.length();
        System.out.println("The  length of the given string is:"+length);
        sc.close();
    }
}
