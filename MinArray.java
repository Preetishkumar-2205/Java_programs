public class MinArray {
     public static void main(String[] args) {
        int arr[]={2,4,5,6,7,8};
        int min=arr[0];
        int index=0;
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]<min)
            {
                min=arr[i];
                index=i;
            }
        }
        System.out.println("The minimum element in the array is "+min +" which was in "+index +"th index position.");
    }
    
}
