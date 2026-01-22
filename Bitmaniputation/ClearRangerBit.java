import java.util.*;
public class ClearRangerBit{
    public static int clearlastElement(int n, int i, int j){
        int a = (~0)<<(j+1);
        int b = (1<<i)-1;
        int result = a | b;
        return n & result;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = sc.nextInt();
        int j = sc.nextInt();
        System.out.println(clearlastElement(n,i, j));
    }
}