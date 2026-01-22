import java.util.*;
public class Clearithbit{
    public static int getElement(int n, int i){
        int bitMask = ~(1<<i);
        return n & bitMask;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = sc.nextInt();
        System.out.println(getElement(n,i));
    }
}