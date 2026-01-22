import java.util.*;
public class checkPowof2{
    public static boolean checkElementPow(int n){
        return (n & (n-1))== 0;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(checkElementPow(n));
    }
}