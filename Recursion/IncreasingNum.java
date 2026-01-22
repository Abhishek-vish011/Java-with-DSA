import java.util.*;
public class IncreasingNum {
 
    public static void increasingOrder(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        increasingOrder(n-1);
        System.out.println(n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        increasingOrder(n);
    }
}