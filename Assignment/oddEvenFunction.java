import java.util.*;
public class oddEvenFunction{
    public static boolean isEven(int num){
        boolean value = false;
        if(num%2==0){
            value = true;
        }
        return value;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.println(isEven(num));
    }
}