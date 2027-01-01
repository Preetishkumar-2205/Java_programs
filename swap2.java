public class swap2 {
    public static void main(String[] args) {
        int a=10,b=20;
        System.out.println("original a value:"+a);
        System.out.println("original b value:"+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("after swaping a value:"+a);
        System.out.println("after swaping b value:"+b);
    }
    
}
