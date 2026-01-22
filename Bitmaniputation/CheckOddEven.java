import java.util.*;
public class CheckOddEven{
    public static void oddEven(int n){
        int bitMask = 1;
        if((n & bitMask)==0){
            System.out.println("Even number");
        }else{
            System.out.println("Odd number");
        }
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        oddEven(n);
    }
}