import java.util.*;
public class averageFunction{
    public static void average(int a, int b, int c){
        int averg = (a + b + c) / 3;
        System.out.print(averg);
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number1: ");
        int a = sc.nextInt();
        System.out.print("Enter a number2: ");
        int b = sc.nextInt();
        System.out.print("Enter a number3: ");
        int c = sc.nextInt();
        average(a,b,c);
    }
}