public class MaxArray {
    public static void main(String[] args) {
        int arr[]={2,4,5,6,7,8};
        int max=arr[0];
        int index=0;
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max=arr[i];
                index=i;
            }
        }
        System.out.println("The max element in the array is "+max +" which was in "+index +"th index position.");
    }
    
}
