import java.util.*;
public class swapFunction{
    public static int swapValue(int a, int b){
        int tem = a;
        a = b;
        b = tem;
        System.out.print(a+ " " +b);
        return 0;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        System.out.print("Enter a number: ");
        int b = sc.nextInt();
        swapValue(a, b);
    }
}