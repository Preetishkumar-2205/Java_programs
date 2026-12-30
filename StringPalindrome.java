import java.util.Scanner;

public class StringPalindrome {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
        System.out.println("Enetr the String:");
        String n=sc.nextLine();
        int length=n.length(); 
        String rev="";
        for(int i=length-1;i>=0;i--)
        {
            char ch=n.charAt(i);
          rev+=ch;
        }
        System.out.println(rev);
        if(n.equalsIgnoreCase(rev))
        {
            System.out.println("The String is Palindrome..");
        }
        else{
            System.out.println("The String is not a Palindrome..");
        }   
        sc.close(); 
}    
}
