import java.util.*;
public class ClearLastiBit{
    public static int clearlastElement(int n, int i){
        int Bitmarks = (~0)<<i;
        return n & Bitmarks;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = sc.nextInt();
        System.out.println(clearlastElement(n,i));
    }
}