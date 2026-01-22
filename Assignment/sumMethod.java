import java.util.*;
public class sumMethod{
    public static int addition(int a){
        int sum = 0;
        while(a>0){
            int lastDigit = a%10;
            sum+=lastDigit;
            a = a/10;
        }
        return sum;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        System.out.print(addition(a));
    }
}