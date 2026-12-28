public class intoverflow {
    public static void main(String[] args) {
        int max=2147483647;
        System.out.println("Integer maximum:"+max);
        int add=1;
        int val=max+add;
        System.out.println("after adding 1 to maximum:"+val);//integer overflow
        long samp=(long)max+add;
        System.out.println("Long after adding 1:"+samp);
    }
}
