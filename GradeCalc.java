import java.util.Scanner;
public class GradeCalc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total=0;
        char grade='\0';
        System.out.println("Enter the 5 subjects marks:");
        int marks[] = new int[5];
        for(int i=0;i<=4;i++)
        {
            marks[i]=sc.nextInt();
            total+=marks[i];
        }
        int avg=total/5;
        if(avg>0 && avg<100)
        {
            if(avg>=90)
                grade='A';
            else if(avg>=75)
                grade='B';
            else if(avg>=60)
                grade='C';
            else if(avg>=50)
                grade='P';
            else
                grade='F';
        }
        else
            System.out.println("The averge value is wrong! Try again..");

        System.out.println("The total marks of 5 subjects:"+total);
        System.out.println("The average mark of 5 subjects:"+avg);
        System.out.println("Grade for the mark:"+grade);
    }
}
