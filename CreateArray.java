import java.util.Scanner;
public class CreateArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[5];
        System.out.println("Enter the array values upto "+arr.length +" is:");
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }
   System.out.println("The array values:");
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}
