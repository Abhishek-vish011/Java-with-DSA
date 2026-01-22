import java.util.*;
public class DecreasingNum {

    public static void decreasingOrder(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        System.out.print(n+" ");
        decreasingOrder(n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        decreasingOrder(n);
        }
}