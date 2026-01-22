import java.util.*;
public class SwapNumber{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        a = a ^ b; // 101 ^ 110 = 011
        b = a ^ b; // 011 ^ 110 = 101
        a = a ^ b; // 011 ^ 101 = 110
        System.out.print(a+" "+b);
    }
}